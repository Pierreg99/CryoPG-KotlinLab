from pathlib import Path
import json
import re
import sys
import xml.etree.ElementTree as ET

root = Path(__file__).resolve().parents[1]
errors = []
for p in root.rglob("*.md"):
    if any(x in (".git", "build", ".gradle", "node_modules") for x in p.parts):
        continue
    for target in re.findall(r'\]\(([^)\s]+)\)|src="([^"]+)"', p.read_text(encoding="utf-8")):
        link = next(x for x in target if x).split("#", 1)[0]
        if link and not re.match(r"^[a-zA-Z]+:", link) and not (p.parent / link).exists():
            errors.append(f"{p.relative_to(root)}: {link}")
for p in (root / "assets").rglob("*.svg"):
    try:
        ET.parse(p)
    except ET.ParseError as exc:
        errors.append(f"{p.relative_to(root)}: {exc}")
rows = json.loads((root / "masterclass/roadmap.json").read_text(encoding="utf-8"))
if [r["id"] for r in rows] != list(range(1, 101)):
    errors.append("Roadmap must contain exactly phases 1–100")
if errors:
    print("\n".join(errors))
    sys.exit(1)
print("Documentation links, SVG XML and 100-phase ledger verified")
