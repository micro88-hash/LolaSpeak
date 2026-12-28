"""
Offline content of the first-launch questionnaire (FirstLaunchActivity: "What's your English level?", topics,
reviews, ...).

The questionnaire reads the server answers of
    GET /api/v1/users_preferences/first_launch   topics + reviews (English, and Korean titles)
    GET /api/v1/struggles   GET /api/v1/hows   GET /api/v1/whys   GET /api/v1/how_you_find_us (with ages)
In offline mode these answers come from the DB table asset_json, rows first_launch/*.json, added by
migration 17 -> 18 from app/src/main/assets/database/first_launch_v18.sql (this script's output). The answers
the user gives are kept in the table user_preferences (FirstLaunchRepository).

Source: the saved responses of the LolaSpeak API Postman collection (API_BACKUP), kept in
tools/first_launch/first_launch_content.json. Images are bundled in app/src/main/assets/first_launch/ and
referenced as file:///android_asset/first_launch/... so nothing is downloaded at runtime. The collection has no
saved answer for GET /api/v1/whys: that list is empty (the questionnaire's current page set does not use it).

usage:
    python tools/first_launch/build_first_launch.py                     # build the SQL from first_launch_content.json
    python tools/first_launch/build_first_launch.py --postman <file>    # also refresh the source + images
"""
import json
import os
import re
import sys
import urllib.parse
import urllib.request

ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
SOURCE = os.path.join(ROOT, "tools", "first_launch", "first_launch_content.json")
IMAGES = os.path.join(ROOT, "app", "src", "main", "assets", "first_launch")
OUT = os.path.join(ROOT, "app", "src", "main", "assets", "database", "first_launch_v18.sql")
ASSET_URI = "file:///android_asset/first_launch/"

# asset_json row -> (GET path in the collection, saved response name or None for the first one)
DOCUMENTS = {
    "first_launch/first_launch.json": ("/api/v1/users_preferences/first_launch", "success"),
    "first_launch/first_launch_ko.json": ("/api/v1/users_preferences/first_launch", "success_k"),
    "first_launch/struggles.json": ("/api/v1/struggles", None),
    "first_launch/hows.json": ("/api/v1/hows", None),
    "first_launch/whys.json": ("/api/v1/whys", None),
    "first_launch/how_you_find_us.json": ("/api/v1/how_you_find_us", None),
}


def sql_str(text):
    """Exact text as a hex literal (as tools/build_asset_json_sql.py)."""
    return "CAST(X'%s' AS TEXT)" % text.encode("utf-8").hex().upper()


def local_name(url):
    """https://cdn-eu.lolaenglish.com/paywall%2FUserspic%2FTonya%20copy.webp?alt=... -> tonya_copy.webp"""
    path = urllib.parse.unquote(urllib.parse.urlparse(url).path)
    return re.sub(r"[^a-z0-9_.]", "_", path.rsplit("/", 1)[-1].lower())


def requests(items):
    for item in items:
        if "item" in item:
            yield from requests(item["item"])
        else:
            yield item


def refresh_source(postman):
    """Takes the saved GET answers out of the Postman collection and downloads every image they use."""
    collection = json.load(open(postman, encoding="utf-8"))
    content = {}
    for row, (path, response_name) in DOCUMENTS.items():
        body = None
        for item in requests(collection["item"]):
            raw = item["request"]["url"].get("raw", "") if isinstance(item["request"]["url"], dict) else ""
            if item["request"].get("method") != "GET" or not raw.split("?")[0].endswith(path):
                continue
            for response in item.get("response", []):
                if response_name is None or response.get("name") == response_name:
                    body = json.loads(response["body"])
                    break
        if body is None:
            print(f"{row}: no saved answer for GET {path}, empty list")
            body = {"data": []}
        content[row] = body
    with open(SOURCE, "w", encoding="utf-8", newline="\n") as fh:
        json.dump(content, fh, ensure_ascii=False, indent=1)
    os.makedirs(IMAGES, exist_ok=True)
    for url in sorted(set(image_urls(content))):
        target = os.path.join(IMAGES, local_name(url))
        if os.path.exists(target):
            continue
        request = urllib.request.Request(url, headers={"User-Agent": "Mozilla/5.0"})
        with urllib.request.urlopen(request, timeout=60) as response, open(target, "wb") as fh:
            fh.write(response.read())
        print("downloaded", os.path.basename(target))


def image_urls(node):
    if isinstance(node, dict):
        for value in node.values():
            yield from image_urls(value)
    elif isinstance(node, list):
        for value in node:
            yield from image_urls(value)
    elif isinstance(node, str) and node.startswith("http"):
        yield node


def localize(node):
    """CDN image URLs -> bundled assets."""
    if isinstance(node, dict):
        return {key: localize(value) for key, value in node.items()}
    if isinstance(node, list):
        return [localize(value) for value in node]
    if isinstance(node, str) and node.startswith("http"):
        name = local_name(node)
        if not os.path.exists(os.path.join(IMAGES, name)):
            raise SystemExit(f"missing image {name}: run with --postman to download it")
        return ASSET_URI + name
    return node


def main():
    if "--postman" in sys.argv:
        refresh_source(sys.argv[sys.argv.index("--postman") + 1])
    content = json.load(open(SOURCE, encoding="utf-8"))
    lines = [
        "-- first-launch questionnaire content (asset_json first_launch/*), built by tools/first_launch/build_first_launch.py",
        "-- one statement per line (BackendDatabase.execSqlAsset)",
    ]
    for row in DOCUMENTS:
        data = json.dumps(localize(content[row]), ensure_ascii=False, separators=(",", ":"))
        lines.append("INSERT OR REPLACE INTO `asset_json` (`name`, `data`) VALUES ('%s', %s)" % (row, sql_str(data)))
    with open(OUT, "w", encoding="utf-8", newline="\n") as fh:
        fh.write("\n".join(lines) + "\n")
    print(f"{len(DOCUMENTS)} documents -> {OUT}")


if __name__ == "__main__":
    main()
