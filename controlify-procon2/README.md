# Controlify ProCon 2 Support

Client-side Fabric 26.3 development scaffold for Nintendo Switch 2 Pro Controller support.

This first build establishes the correct 26.3 Fabric entrypoint and an isolated HID transport seam. Native HID enumeration and the Controlify v4 adapter are still pending hardware/API verification; this is an untested `dev` build, not a user-facing release.

Build with `./gradlew build`. The existing unrelated project in the parent directory is intentionally untouched.
