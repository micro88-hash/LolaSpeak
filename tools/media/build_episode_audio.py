"""
Episodes play as audio only: the soundtracks of the 125 episodes become small mono AAC files in the OBB.

    python tools/media/build_episode_audio.py [H:/lola_media]

Source (never changed): <lola_media>/episode_data_info_info/
    video/video_<id>.mp4                                   the episode (its audio track = the practice soundtrack,
                                                           the learner's lines are silent)
    originalSoundTrack/originalSoundTrack_<id>.mp3         the same soundtrack with the learner's lines spoken
                                                           (the "native" version that Review can switch to)
<id> is the row id of the table episode_data_info_info.

Output: obb/content/episode/
    audio_<id>.m4a     practice soundtrack   -> DB column episode_data_info_info.video
    native_<id>.m4a    native soundtrack     -> DB column episode_data_info_info.nativeVideo
The DB points at them with `file:///android_asset/episode/...` (BackendDatabase migration 20 -> 21,
EPISODE_AUDIO_SQL), the app extracts one file when it is played (ObbAssets.mediaFile).

AAC in MP4 (not Opus/Ogg) because the practice screen seeks to the start of every phrase and the MP4 sample
table makes those seeks exact. Files that are already there are kept (delete the folder to re-encode).
The folder is outside obb/content/media, so tools/media/build_local_media.py does not delete it.
"""
import os
import subprocess
import sys
from concurrent.futures import ThreadPoolExecutor

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
OUT = os.path.join(ROOT, "obb", "content", "episode")
BITRATE = "48k"


def ffmpeg_exe():
    try:
        import imageio_ffmpeg
        return imageio_ffmpeg.get_ffmpeg_exe()
    except ImportError:
        return "ffmpeg"


def encode(ffmpeg, source, target):
    if os.path.exists(target) and os.path.getsize(target) > 0:
        return "kept"
    if not os.path.exists(source):
        return "missing " + source
    tmp = target + ".tmp.m4a"
    cmd = [ffmpeg, "-v", "error", "-y", "-i", source, "-vn", "-map", "0:a:0", "-ac", "1",
           "-c:a", "aac", "-b:a", BITRATE, "-movflags", "+faststart", tmp]
    result = subprocess.run(cmd, capture_output=True, text=True, errors="ignore")
    if result.returncode != 0:
        if os.path.exists(tmp):
            os.remove(tmp)
        return "failed " + result.stderr.strip()[-300:]
    os.replace(tmp, target)
    return "encoded"


def native_source(src, i):
    """originalSoundTrack_<id>.mp3 (one episode has an .mp4 there); the extension is not fixed."""
    folder = os.path.join(src, "originalSoundTrack")
    for ext in (".mp3", ".mp4", ".m4a", ".wav"):
        path = os.path.join(folder, f"originalSoundTrack_{i}{ext}")
        if os.path.exists(path):
            return path
    return os.path.join(folder, f"originalSoundTrack_{i}.mp3")


def main():
    media = sys.argv[1] if len(sys.argv) > 1 else "H:/lola_media"
    src = os.path.join(media, "episode_data_info_info")
    os.makedirs(OUT, exist_ok=True)
    ffmpeg = ffmpeg_exe()
    ids = sorted(int(name[len("video_"):-len(".mp4")]) for name in os.listdir(os.path.join(src, "video"))
                 if name.startswith("video_") and name.endswith(".mp4"))
    jobs = []
    for i in ids:
        jobs.append((os.path.join(src, "video", f"video_{i}.mp4"), os.path.join(OUT, f"audio_{i}.m4a")))
        jobs.append((native_source(src, i), os.path.join(OUT, f"native_{i}.m4a")))
    with ThreadPoolExecutor(max_workers=max(2, (os.cpu_count() or 4) - 1)) as pool:
        results = list(pool.map(lambda job: encode(ffmpeg, *job), jobs))
    problems = [(job[0], r) for job, r in zip(jobs, results) if r not in ("kept", "encoded")]
    for source, message in problems:
        print("!!", source, message)
    size = sum(os.path.getsize(os.path.join(OUT, f)) for f in os.listdir(OUT))
    print(f"{len(ids)} episodes, {results.count('encoded')} encoded, {results.count('kept')} kept, "
          f"{len(problems)} problems, {size / 1e6:.1f} MB in {OUT}")
    if problems:
        sys.exit(1)


if __name__ == "__main__":
    main()
