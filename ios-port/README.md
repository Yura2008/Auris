# Auris personal iOS port

Base: `auris-3.3-personal`. Target: an English-language native iPhone app, with the same personal playlist and recording-matching fixes and feature parity. Preserve upstream GPL-3.0 notices.

This independent Gradle build is the first migration step. It builds a Kotlin/Native framework directly from the personal branch's shared models, playlist types, queue logic, Automix calculations, and other common sources. It deliberately does **not** create an IPA or claim to be an installable player.

On an Apple Silicon Mac with Xcode and JDK 21:
```sh
./gradlew -p ios-port jvmTest iosSimulatorArm64Test linkReleaseFrameworkIosArm64
```

Remaining release gates:
- Port reusable JVM-only UI components and player resources; English strings only for iOS.
- Port native audio playback, audio session, background playback, lock-screen controls, and supported codecs; implement real DSP and Automix, not placeholder controls.
- Port local playlist storage and the personal wrong-recording matching regression fixes from the JVM/Android sources; preserve library, queue, settings, and data import.
- Implement iOS file import, offline library, artwork, lyrics, and authorized source integrations without Android-specific APIs.
- Test the real screens and controls, and check all features against the personal Android version; disclose platform-specific gaps.
- Build a complete device app using Xcode, then package an unsigned IPA for user-side signing. Verify its package structure and test a signed installation.

Keep the personal Android branch untouched.
