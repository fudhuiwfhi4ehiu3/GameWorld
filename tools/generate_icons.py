#!/usr/bin/env python3
"""Generate Android launcher PNG resources from the checked-in SVG sources."""

from pathlib import Path
import cairosvg

ROOT = Path(__file__).resolve().parents[1]
APP_RES = ROOT / "app" / "src" / "main" / "res"
ICON_SVG = ROOT / "icon.svg"
FOREGROUND_SVG = ROOT / "icons" / "launcher_foreground.svg"

# Legacy launcher image sizes in pixels, by Android density bucket.
LEGACY_SIZES = {
    "mdpi": 48,
    "hdpi": 72,
    "xhdpi": 96,
    "xxhdpi": 144,
    "xxxhdpi": 192,
}

# Adaptive-icon foreground assets use 108 dp per density bucket.
FOREGROUND_SIZES = {
    "mdpi": 108,
    "hdpi": 162,
    "xhdpi": 216,
    "xxhdpi": 324,
    "xxxhdpi": 432,
}


def render(svg_path: Path, destination: Path, size: int) -> None:
    destination.parent.mkdir(parents=True, exist_ok=True)
    cairosvg.svg2png(
        url=str(svg_path),
        write_to=str(destination),
        output_width=size,
        output_height=size,
    )


def main() -> None:
    # Requested standalone 512 x 512 PNG export.
    render(ICON_SVG, ROOT / "icons" / "icon_512.png", 512)

    for density, size in LEGACY_SIZES.items():
        folder = APP_RES / f"mipmap-{density}"
        render(ICON_SVG, folder / "ic_launcher.png", size)
        render(ICON_SVG, folder / "ic_launcher_round.png", size)
        render(
            FOREGROUND_SVG,
            folder / "ic_launcher_foreground.png",
            FOREGROUND_SIZES[density],
        )

    print("Generated icons/icon_512.png and Android launcher PNG resources.")


if __name__ == "__main__":
    main()
