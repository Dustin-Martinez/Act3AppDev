# Act3AppDev — National University Campus Gallery

An Android application built in Java demonstrating nested weighted layouts (`LinearLayout` with `weightSum` and `layout_weight`), layered `RelativeLayout` cards, bitmap XML drawable wrappers, and interactive `AlertDialog` popups across seven National University campuses.

## Features
- **Proportional 7-Block Collage:**
  - **Left Column (3 equal rows):** NU Manila, NU Laguna, NU Baliwag (`weightSum="3"`)
  - **Right Column (4 equal rows):** NU MOA, NU Dasmarinas, NU Clark, NU Bacolod (`weightSum="4"`)
- **Layered Visual Cards:** Full-bleed `centerCrop` campus photography paired with translucent color overlays and centered campus titles.
- **Interactive Campus Popups:** Tapping any campus tile triggers an `AlertDialog` displaying the selected campus name and location details.

## Project Structure
```text
app/src/main/
├── java/com/example/act3appdev/
│   └── MainActivity.java            # View bindings, EdgeToEdge insets, and AlertDialog click listeners
└── res/
    ├── drawable/
    │   ├── numanila.jpg             # Raw campus image assets (converted from NUIS .webp to .jpg)
    │   ├── nulaguna.jpg
    │   ├── numoa.jpg
    │   ├── nudasma.jpg
    │   ├── nubaliwag.jpg
    │   ├── nuclark.jpg
    │   ├── nubacolod.jpg
    │   ├── bgmanila.xml             # Bitmap XML drawable wrappers
    │   ├── bglaguna.xml
    │   ├── bgmoa.xml
    │   ├── bgdasma.xml
    │   ├── bgbaliwag.xml
    │   ├── bgclark.xml
    │   └── bgbacolod.xml
    └── layout/
        └── activity_main.xml        # 3-left / 4-right proportional LinearLayout grid
