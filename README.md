# Screen Dimmer

A lightweight Android utility that lets your screen go darker than your device's minimum system brightness, by placing a configurable translucent overlay on top of whatever you're using.

Built primarily for OnePlus/OxygenOS devices, requires no root, and works while you switch between other apps.

## Why

Most Android phones have a minimum brightness that's still too bright for a dark room, night reading, or bedtime use. Screen Dimmer adds a software dimming layer on top of the system brightness, so:

```
System brightness: 10%
        +
   Dimmer: 50%
        =
Perceived brightness lower than
the normal 10% floor
```

## Status

🚧 **Early development — Increment 1 complete.**

Currently working:
- Overlay permission request + detection
- A toggleable full-screen translucent overlay (0–80% opacity, adjustable via slider)
- Overlay covers the full display including notch/status bar area

Not yet implemented:
- Overlay does **not** currently persist when you leave the app (no foreground service yet — coming in Increment 2)
- No saved settings/persistence yet
- Presets, floating control, Quick Settings tile, scheduling, per-app profiles, and custom overlay colors are all planned post-MVP features, not yet built

See [Roadmap](#roadmap) below for what's next.

## Screenshots

*(add a screenshot or two here once the UI is a bit further along)*

## Requirements

- Android device (tested on OnePlus, OxygenOS)
- Android 15+ recommended (minSdk 35)
- "Display over other apps" permission (requested in-app, no manual setup needed)
- No root required

## Installation

This app is not on the Play Store (yet). To install:

1. Go to the [Releases](../../releases) page of this repo
2. Download the latest `.apk` from the most recent release
3. On your phone, allow "Install unknown apps" for whichever app you used to download it (Settings → Apps → your browser/file manager → Install unknown apps)
4. Open the downloaded APK and tap Install
5. Open the app, grant the overlay permission when prompted, and you're good to go

## Tech stack

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **Architecture:** MVVM
- **Persistence (planned):** Jetpack DataStore
- **Overlay mechanism:** Android `WindowManager` + `TYPE_APPLICATION_OVERLAY`
- **Build:** Gradle (Kotlin DSL)
- `minSdk 35`, `targetSdk 37`

## Project structure

```
app/src/main/java/com/apoorv/screendimmer/
├── MainActivity.kt
├── ui/
│   ├── screens/        # Compose screens (HomeScreen, SettingsScreen)
│   ├── components/     # Reusable Compose components
│   └── theme/           # Material theme, color, typography
├── overlay/
│   └── DimmerOverlayManager.kt   # Owns the WindowManager overlay window
├── service/             # Foreground service (Increment 2, in progress)
├── data/                # Settings/persistence (planned)
└── utils/
    └── PermissionUtils.kt
```

## Permissions used

| Permission | Why |
|---|---|
| `SYSTEM_ALERT_WINDOW` | Required to draw the dimming overlay on top of other apps |

No other permissions are requested. The app does not collect, transmit, or store any personal data.

## Roadmap

- [x] Overlay permission handling
- [x] Toggleable full-screen overlay with adjustable opacity
- [ ] Foreground service — overlay persists across app switches
- [ ] Battery optimization exemption prompt (for reliable background behavior on OxygenOS)
- [ ] Persistent settings (remember last dimming level/state)
- [ ] Presets (Night, Reading, Movie, Extra Dark)
- [ ] Floating control
- [ ] Quick Settings tile
- [ ] Scheduling
- [ ] Per-app dimming profiles
- [ ] Custom overlay colors (warm filter, etc.)

## Building from source

1. Clone this repo
2. Open in Android Studio
3. Let Gradle sync
4. Run on a physical device or emulator (API 35+ recommended; overlay/background behavior is best tested on a real device)

## License

*(add your preferred license here — MIT is a common simple choice for personal projects; add a `LICENSE` file if you pick one)*

## Disclaimer

This is a personal/hobby project, not affiliated with OnePlus or Google. Use at your own discretion.
