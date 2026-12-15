<p align="center"><img src="docs/logo.png" width="160" alt="Theme logo"></p>

# Theme — Icon Design Studio

[![Android CI](../../actions/workflows/android-ci.yml/badge.svg)](../../actions/workflows/android-ci.yml)
![Min SDK](https://img.shields.io/badge/minSdk-23-blue)
![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF)
![License](https://img.shields.io/badge/license-MIT-green)

A professional Android starter built with **Kotlin** and **Jetpack Compose (Material 3)** for designing app icons.

> 🇧🇩 বাংলায় সম্পূর্ণ গাইড: [docs/GITHUB_GUIDE_BN.md](docs/GITHUB_GUIDE_BN.md) · প্রজেক্ট বিশ্লেষণ: [docs/ANALYSIS_BN.md](docs/ANALYSIS_BN.md)

## Visual direction
- Restrained light interface: soft off-white / cool grey surfaces
- Deep navy typography, muted indigo primary, subtle lavender accents
- Clean cards, fine borders, consistent rounded corners
- Colorful gradients reserved for icon previews and featured artwork

## Included screens
- Home dashboard
- Icon Studio with live gradient preview
- Six style presets: Glass, Gradient, Neon, Minimal, 3D, Metallic
- Rounded and circular preview shapes
- Icon pack gallery placeholder
- Saved designs placeholder

## Get the APK without installing anything
1. Push this repo to GitHub.
2. Open the **Actions** tab → latest **Android CI** run → download the **ThemeIconStudio-debug-apk** artifact.
3. Or push a tag (`git tag v0.1.0 && git push origin v0.1.0`) to get an APK on the **Releases** page.

## Build locally
Requirements: JDK 17, Android SDK 35 (Android Studio Ladybug or newer).

```bash
./gradlew assembleDebug        # APK → app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug         # install on a connected device / emulator
./gradlew lintDebug            # lint report
```

## Project structure
```
app/src/main/
├── java/com/theme/iconstudio/MainActivity.kt   # all UI (Compose) — split into files as it grows
├── res/                                        # launcher icon, strings
└── AndroidManifest.xml
.github/workflows/                              # CI + release pipelines
docs/                                           # guides
```

## Roadmap
1. Image picker and crop/scale controls
2. PNG rendering and export
3. Room database for saved projects and favorites
4. User-confirmed Android shortcut creation
5. Optional AI generation through a secure backend (never put API keys in the app)
6. Accessibility, device compatibility and performance testing

See [docs/ANALYSIS_BN.md](docs/ANALYSIS_BN.md) for suggested next refactors (split `MainActivity.kt`, add ViewModel, tests).

## License
[MIT](LICENSE)
