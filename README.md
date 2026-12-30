# JARVIS REMOTE X

Native Android remote-support project for two Android phones.

## Implemented in the current feature branch

- Kotlin + Jetpack Compose Android application scaffold.
- User-initiated Android MediaProjection approval flow.
- Non-exported foreground service declared specifically for media projection.
- Persistent foreground notification with a Stop action while the permission session is active.
- Explicit UI disclosure that this milestone does not transmit screen content or connect to another phone.
- GitHub Actions debug APK build and artifact upload workflow.

## Still required for real two-phone remote support

1. Secure pairing service with short-lived, single-use codes and mutual device approval.
2. Authenticated signaling and encrypted peer-to-peer transport (for example, WebRTC with a properly secured signaling service).
3. Screen frame capture and live viewer with reconnect, network-loss and session-expiry handling.
4. Separate opt-in voice session and, if supported, camera session with visible indicators.
5. User-selected file transfer with explicit receive approval.
6. Remote touch assistance only where Android/OEM APIs permit it and after separately disclosed Accessibility consent.
7. Automated tests, two-device testing, security review, signed release and distribution.

## Security boundaries

- No hidden camera/microphone activation, silent recording, permission bypass, stealth persistence, credential/OTP capture or unattended control.
- Every sensitive session must be initiated and stoppable by the device owner.
- Android's MediaProjection consent is required for each screen-capture session. A foreground notification remains visible.
- Android does not provide unrestricted remote control to ordinary apps. Accessibility-based assistance is limited, user-enabled and device-dependent.

## Build

GitHub Actions builds with Java 17 and Gradle 8.11.1. The APK is uploaded as a workflow artifact only after a successful build.

## Current status

This is an implementation milestone for the local screen-session permission lifecycle, not a complete remote-control product. No live remote viewing or remote input is claimed until pairing, transport and two-device tests are complete.
