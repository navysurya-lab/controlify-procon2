package com.homebrew.controlifyprocon2;

/** Minimal, platform-neutral transport seam for the Switch 2 Pro Controller. */
final class ProCon2HidTransport {
    static final int NINTENDO_VENDOR_ID = 0x057E;
    static final int PROCON2_PRODUCT_ID = 0x2069;

    boolean isAvailable() {
        // Native HID enumeration is added behind this seam; never fail mod startup
        // when the optional controller or a platform HID backend is absent.
        return false;
    }
}
