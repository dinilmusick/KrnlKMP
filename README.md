# KrnlKMP

Backend / Service Semantic Kernel (`Krnl`) for **Kotlin Multiplatform** (Android / JVM & iOS) in the **ULTRST Armada** ecosystem.

## Targets
- `jvm()` (Android / JVM compatible)
- `iosArm64()`, `iosSimulatorArm64()`, `iosX64()`

## Responsibilities
- Explicit service lifecycle state machine
- Deterministic invalid-transition errors
- Typed service operations & `ServiceRegistry`
- Built-in `TelemetryController`

## Build & Test
```bash
gradle jvmTest --no-daemon
```
