# AutoSwitch

Prototype Android app that detects YouTube and Telegram foreground launches via AccessibilityService and opens the associated companion VPN app.

- YouTube -> ByeDPI (package ID may need adjustment)
- Telegram -> Happ (supports two commonly used IDs; verify installed package ID)
- GitHub Actions builds a debug APK and uploads it as an artifact.

## Build
Run the **Build AutoSwitch APK** workflow in GitHub Actions, or push to main. Download the artifact `AutoSwitch-debug-apk`.

## Important limitations
This prototype only opens the corresponding companion app and returns to the selected app. It does **not** automatically press Connect or bypass Android's VPN consent prompt. App package identifiers vary by distribution, and must be verified on the target phone. Android permits only one active VPN service at a time. Accessibility access must be explicitly enabled by the user.

This is not yet a verified seamless VPN switcher. Test on the target device before relying on it.
