package com.homebrew.controlifyprocon2;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Bootstrap for the ProCon 2 Controlify companion.
 *
 * <p>The transport is intentionally isolated behind {@link ProCon2HidTransport};
 * this keeps the Fabric entrypoint safe on machines without a controller and
 * gives the Controlify adapter a single place to consume normalized input.</p>
 */
public final class ControlifyProCon2 implements ClientModInitializer {
    public static final String MOD_ID = "controlify-procon2";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        ProCon2HidTransport transport = new ProCon2HidTransport();
        LOGGER.info("Controlify ProCon 2 support initialized (USB transport available: {})", transport.isAvailable());
    }
}
