# Moto Game Booster 🎮⚡

Android app that uses **Shizuku** to apply **320 ADB commands** for maximum gaming performance on Motorola devices.

No root required — uses Shizuku for ADB-level system modification.

---

## 📊 Total: 320 ADB Commands

| Category | Commands | Description |
|----------|----------|-------------|
| Touch Latency | 35 | Eliminates ALL touch input delays |
| Fluidity & Animations | 46 | Maximum smoothness, 0 animations |
| Touch & Mouse Sensitivity | 36 | Maximum sensitivity, raw input |
| Vibration Removal | 34 | Removes ALL device vibrations |
| GPU Optimization | 34 | Forces GPU, optimizes caches |
| CPU Optimization | 42 | Performance mode, disable throttling |
| Memory Optimization | 30 | Frees RAM, reduces overhead |
| Network Optimization | 30 | Low-latency network for gaming |
| Motorola-Specific | 27 | Moto Display, gestures, game mode |

---

## 🏎️ Touch Latency Reduction (35 commands)
- Disables pointer location, show touches, palm rejection, hover events
- Sets touch debounce to 0ms, touch blocking period to 0
- Reduces long press timeout to 100ms, double tap to 100ms
- Disables touch exploration, magnification, accessibility services
- Disables input resampling, prediction, batching
- Sets input dispatch to immediate, touch slop to 2px minimum
- Increases max input events to 500/sec
- Disables touch filtering mode entirely

## ⚡ Fluidity & Animations (46 commands)
- ALL animations set to 0.0 (window, transition, animator)
- Forces refresh rate to 144Hz (peak and minimum)
- Disables VSync swap interval completely
- Disables SurfaceFlinger backpressure and GL backpressure
- Sets early phase offsets to 250μs for faster rendering
- Enables unsignaled buffer latching
- Forces hardware UI rendering and composition
- Disables dirty region rendering, force dark mode rendering
- Sets EGL buffer count to 2 (minimum latency)
- Enables scrolling cache, purgeable assets
- Sets max window manager events to 500/sec
- Disables all system sounds (power, lockscreen, charging)
- Locks rotation to prevent sensor overhead

## 🎯 Touch & Mouse Sensitivity MAX (36 commands)
- Pointer speed to absolute maximum (7/7)
- Mouse and trackpad speed to maximum
- Enables HIGH touch sensitivity (gloves mode)
- Disables pointer/mouse acceleration (raw input mode)
- Touch sample rate to 300Hz
- Touch report rate to 300Hz
- Touch scan period to 2ms
- Disables ALL touch filters: smoothing, noise, edge, grip, palm, jitter, averaging, interpolation
- Touch pressure threshold to minimum (1)
- Touch down timeout to 0ms
- Supports 10 simultaneous touch points
- Input device gain to maximum (10)
- Input sensitivity to maximum

## 📳 Complete Vibration Removal (34 commands)
- Disables ALL haptic feedback (system, keyboard, navigation, touch)
- Removes ring, notification, alarm, media vibration intensity
- Disables tactile feedback, vibrate on touch, vibrate on keypress
- Disables charging vibration, ramping ringer vibration
- Cancels all active vibrations via vibrator_manager
- Disables system sound effects
- Motorola-specific: moto_haptic, moto_vibrate_on_touch, moto_keyboard_vibration
- Sets all haptic properties to 0

## 🖥️ GPU Optimization (34 commands)
- Forces GPU rendering for ALL apps
- Uses Skia GL renderer
- Disables MSAA, GPU debug layers, overdraw detection
- GPU texture cache: 96MB
- GPU layer cache: 64MB
- GPU path cache: 32MB
- GPU text cache: 2048x2048 (small), 4096x4096 (large)
- FBO cache: 32 entries
- Forces GPU composition type
- GPU governor set to performance
- GPU boost enabled, max frequency
- Disables Vulkan debug layers
- Enables game driver for all apps

## ⚙️ CPU Optimization (42 commands)
- Background processes limited to 2
- CPU governor: performance
- Disables Doze mode completely
- Disables thermal throttling and monitoring
- Disables adaptive battery, app standby, app restrictions
- Dalvik heap: 512MB, growth limit: 256MB
- JIT compilation enabled, code cache: 6MB
- dex2oat: 4 threads, speed filter, 512MB max
- IO scheduler: noop (lowest latency)
- Performance level set to max (9)
- Removes FPS limiter
- Extends foreground grace period to 60s
- Device idle set to maximum value

## 💾 Memory Optimization (30 commands)
- Kills ALL background apps
- Trims SystemUI and Launcher memory
- Disables auto-sync, backup, package verifier
- Disables freeform windows, bubbles
- Disables always-on display, screensaver, doze display
- Disables camera gestures, assistant shortcut
- Enables app freezer for cached apps
- Disables system logging, dropbox, network stats
- Uses 16bpp alpha for memory savings
- Disables dithering

## 🌐 Network Optimization (30 commands)
- Google DNS (8.8.8.8) for lowest latency
- Disables WiFi scan throttle, power save, suspend optimizations
- Reduces WiFi scan interval to 5 minutes
- Disables always-on WiFi scanning
- TCP buffers optimized for: WiFi, LTE, UMTS, HSPA, 5G
- Initial receive window set to 60
- TCP congestion control: cubic
- Disables captive portal detection
- Mobile data always on
- Disables network recommendations
- Bluetooth profiles optimized for controllers

## 📱 Motorola-Specific (27 commands)
- Disables Moto Display, Peek, Ambient display
- Disables ALL Moto gestures: chop-chop, twist-twist, flip-to-DND, lift-to-unlock
- Enables Moto Game Mode and Performance Mode
- Disables edge touch rejection, enables edge sensitivity
- Sets touch response to "fast"
- Disables Moto camera gesture, sensor wakeup, proximity wakeup
- Disables Moto Discovery, Moto Assist, Moto bug reports
- Sets battery optimization to "gaming" profile

---

## 📋 Requirements

1. **Shizuku** app installed and running
2. Android 8.0+ (API 26+)
3. Motorola device recommended (most commands work on any Android)

## 🚀 Setup

1. Install [Shizuku](https://play.google.com/store/apps/details?id=moe.shizuku.privileged.api) from Play Store
2. Start Shizuku:
   - **Android 11+** (no PC): Settings → Developer Options → Wireless Debugging → Pair device
   - **Any Android** (PC): `adb shell sh /storage/emulated/0/Android/data/moe.shizuku.privileged.api/start.sh`
3. Install Moto Game Booster APK
4. Grant Shizuku permission when prompted
5. Tap **BOOST** 🚀

## 🔨 Building

```bash
# Open in Android Studio and build, OR:
./gradlew assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## 🎮 App Features

- **One-tap BOOST** — Applies all 320 commands instantly
- **Per-category control** — Toggle and apply categories individually
- **Progress tracking** — Real-time progress with success/fail counts
- **RESET button** — Restores default settings
- **Dark gaming UI** — Clean dark theme with accent colors
- **Shizuku integration** — No root needed, just ADB-level permissions

## ⚠️ Warnings

- Some commands require a **reboot** to take full effect
- Disabling thermal throttling may cause **overheating** during extended sessions
- Some commands are device-specific and may fail silently on unsupported devices
- Use RESET to restore defaults after gaming sessions
- Network DNS changes affect all apps globally

## 📄 License

MIT License — Free to use, modify, and distribute.
