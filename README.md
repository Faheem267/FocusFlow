# FocusFlow

Native Android Pomodoro and focus-tracking application (Day 1 foundation).

## Setup

- **Package:** `com.example.focusflow`
- **Language:** Kotlin 2.0.21
- **UI:** Jetpack Compose + Material 3
- **Architecture:** MVVM with Hilt, Navigation Compose, Coroutines/Flow
- **Minimum SDK:** 26 (Android 8.0) — chosen for native `java.time` support and broad device coverage while keeping a modern baseline; target/compile SDK 35.

## Build & test

```bash
gradlew.bat assembleDebug
gradlew.bat testDebugUnitTest
```

## Structure

```
app/src/main/java/com/example/focusflow/
├── FocusFlowApp.kt            # @HiltAndroidApp
├── MainActivity.kt            # @AndroidEntryPoint, edge-to-edge host
├── core/
│   ├── di/                    # Hilt bindings (Clock)
│   ├── navigation/            # Destinations, bottom bar, NavHost, root scaffold
│   └── ui/                    # Theme, spacing, reusable components
└── feature/
    ├── dashboard/             # Home dashboard, summary, UI state & ViewModel
    ├── focus/                 # Visual focus timer card (placeholder)
    ├── tasks/                 # Tasks placeholder
    ├── history/               # History placeholder
    └── settings/              # Settings placeholder
```

Day 1 uses presentation-only sample state; persistence, real timer behavior and settings storage arrive in later milestones.
