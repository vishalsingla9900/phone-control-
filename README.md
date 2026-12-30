# JARVIS REMOTE X

Native Android remote-support project for two Android phones.

## Product goal

Provide transparent, consent-based remote assistance between two devices owned or explicitly authorized by their users. This is not a stealth-access or retaliation tool.

## Planned capabilities

- Pair two devices using a short-lived pairing code and an explicit approval on the receiving phone.
- Start screen sharing only after the receiving user taps Start and accepts Android's system MediaProjection prompt.
- Keep an ongoing foreground-service notification visible while screen sharing; provide a persistent Stop control.
- Support voice communication only after a separate, visible opt-in.
- Support file transfer only after the receiving user chooses and approves the files.
- Explore remote touch assistance only where Android's supported APIs and the device owner's explicit Accessibility consent allow it. Clearly disclose the capability and provide an immediate disconnect/revoke path.
- Treat camera sharing as a separate, user-started foreground session with visible Android camera indicators. Never activate a camera remotely or silently.

## Security boundaries

- No hidden camera or microphone activation, silent recording, spyware, permission bypass, Accessibility abuse, boot persistence, or unattended control.
- No collection of credentials, OTPs, private messages, or personal content.
- Pairing codes must expire and be single-use; sessions must be authenticated, encrypted, and revocable.
- The receiver must be able to end a session immediately.
- Do not claim that Android permits unrestricted remote control. Platform restrictions vary by Android version and OEM.

## Implementation status

The repository started as a README-only placeholder. Development is being staged on
`feature/consent-based-remote-support`; `main` is intentionally untouched.

1. Native Android project scaffold and build verification.
2. Secure pairing and session lifecycle.
3. User-approved screen capture and visible foreground session.
4. Encrypted transport and live viewer.
5. Optional voice, file transfer, and compliant remote-assistance capabilities.
6. Security review, device testing, and release.

No APK or working remote session is claimed until the Android project builds and the two-device flow is tested on real devices.

## Build requirements

- Android Studio and a compatible Android SDK.
- Kotlin and Gradle versions pinned by the project.
- Never commit signing keys, API secrets, or production credentials.

## Testing

Each milestone must include automated checks where practical and manual tests on two Android devices. Verify permission denial, session expiry, disconnect, network loss, app backgrounding, and Android-version differences.
