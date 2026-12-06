// WID (28/03/2026) - Districtrel LWJGL3 desktop launcher
package com.libgdx.discintrel.lwjgl3;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.glutils.HdpiMode;
import com.libgdx.discintrel.Controller.DistrinctrelController;

/** Starts the Districtrel desktop game. */
public final class Lwjgl3Launcher extends  DistrinctrelController {
    private Lwjgl3Launcher() {
    }

    public static void main(String[] args) {
        if (StartupHelper.startNewJvmIfRequired()) return;
        createApplication();
    }

    public static Lwjgl3Application createApplication() {
        // LibGDX invokes create(), render(), pause(), resume() and dispose().
        return new Lwjgl3Application(new DistrinctrelController(), getDefaultConfiguration());
    }

    private static Lwjgl3ApplicationConfiguration getDefaultConfiguration() {
        Lwjgl3ApplicationConfiguration configuration = new Lwjgl3ApplicationConfiguration();
        configuration.setTitle("Districtrel");
        configuration.setHdpiMode(HdpiMode.Pixels);
        configuration.useVsync(true);
        configuration.setForegroundFPS(60);
        configuration.setWindowedMode(960, 640);
        configuration.setWindowIcon("libgdx128.png", "libgdx64.png", "libgdx32.png", "libgdx16.png");
        return configuration;
    }
}
