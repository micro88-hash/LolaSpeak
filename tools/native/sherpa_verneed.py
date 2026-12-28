"""Inspect / retarget the ORT version node a sherpa-onnx JNI library asks for.

libsherpa-onnx-jni.so (shared variant) is linked against libonnxruntime.so and
records in .gnu.version_r that it needs the symbol version node
``VERS_<ort version it was built with>`` (e.g. VERS_1.28.2).  The Maven
onnxruntime-android package only exports the node of its own version
(VERS_1.29.0 for 1.29.0), so the Android linker refuses to load the JNI
library:  cannot locate symbol "OrtGetApiBase" referenced by libsherpa-onnx-jni.so

The ONNX Runtime C API is ABI stable across minor releases (OrtGetApiBase()
->GetApi(n) serves every n up to the library's own), so retargeting the
version requirement is safe.  Both version strings have the same length, so
the string in .dynstr is patched in place and vna_hash is recomputed.

usage:
  python sherpa_verneed.py show  <aar-or-so>
  python sherpa_verneed.py patch <in.aar> <out.aar> VERS_1.29.0
"""
import io
import struct
import sys
import zipfile

from elftools.elf.elffile import ELFFile


def elf_hash(name: bytes) -> int:
    h = 0
    for c in name:
        h = ((h << 4) + c) & 0xFFFFFFFF
        g = h & 0xF0000000
        if g:
            h ^= g >> 24
        h &= ~g & 0xFFFFFFFF
    return h


def verneed_entries(data: bytes):
    """Yield (aux_file_offset_of_vna_hash, aux_file_offset_of_vna_name, name,
    name_file_offset) for every Vernaux entry that is a VERS_* node."""
    elf = ELFFile(io.BytesIO(data))
    sec = elf.get_section_by_name(".gnu.version_r")
    if sec is None:
        return []
    dynstr = elf.get_section_by_name(".dynstr")
    base = sec["sh_offset"]
    str_base = dynstr["sh_offset"]
    out = []
    off = 0
    while True:
        vn_version, vn_cnt, vn_file, vn_aux, vn_next = struct.unpack_from("<HHIII", data, base + off)
        aoff = off + vn_aux
        for _ in range(vn_cnt):
            vna_hash, vna_flags, vna_other, vna_name, vna_next = struct.unpack_from("<IHHII", data, base + aoff)
            nm_off = str_base + vna_name
            end = data.index(b"\0", nm_off)
            out.append((base + aoff, vna_hash, data[nm_off:end].decode(), nm_off))
            aoff += vna_next
        if vn_next == 0:
            break
        off += vn_next
    return out


def show(data: bytes, label: str):
    for aux, h, name, _ in verneed_entries(data):
        print(f"{label}: needs {name} (hash {h:#010x}, ok={h == elf_hash(name.encode())})")


def patch_so(data: bytes, new: str) -> bytes:
    buf = bytearray(data)
    for aux, h, name, nm_off in verneed_entries(data):
        if not name.startswith("VERS_"):
            continue
        if len(name) != len(new):
            raise SystemExit(f"cannot patch {name} -> {new}: different length")
        buf[nm_off:nm_off + len(new)] = new.encode()
        struct.pack_into("<I", buf, aux, elf_hash(new.encode()))
    return bytes(buf)


def main():
    cmd = sys.argv[1]
    if cmd == "show":
        path = sys.argv[2]
        if path.endswith(".so"):
            show(open(path, "rb").read(), path)
            return
        z = zipfile.ZipFile(path)
        for n in z.namelist():
            if n.endswith(".so"):
                show(z.read(n), n)
    elif cmd == "patch":
        src, dst, new = sys.argv[2:5]
        zin = zipfile.ZipFile(src)
        with zipfile.ZipFile(dst, "w", zipfile.ZIP_DEFLATED) as zout:
            for info in zin.infolist():
                data = zin.read(info.filename)
                if info.filename.endswith("libsherpa-onnx-jni.so"):
                    data = patch_so(data, new)
                    show(data, info.filename + " (patched)")
                zout.writestr(info, data, compress_type=info.compress_type)


if __name__ == "__main__":
    main()
