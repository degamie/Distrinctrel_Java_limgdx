// WIP (27/03/2026) - Districtrel background audio manager
package com.libgdx.discintrel.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

/** Owns the game's looping background music and its native resources. */
public class SfxManager {
    private static final String MUSIC_PATH = "audio/distrinctrel_bckgnd_music.mp3";

    private Music ambience;

    public void create() {
        if (ambience != null || Gdx.audio == null) return;
        try {
            ambience = Gdx.audio.newMusic(Gdx.files.internal(MUSIC_PATH));
            ambience.setLooping(true);
            ambience.setVolume(0.35f);
            ambience.play();
        } catch (RuntimeException audioError) {
            // Audio should never prevent the game itself from starting.
            if (Gdx.app != null) {
                Gdx.app.error("Districtrel", "Background music could not be started.", audioError);
            }
            ambience = null;
        }
    }

    public void pause() {
        if (ambience != null && ambience.isPlaying()) ambience.pause();
    }

    public void resume() {
        if (ambience != null && !ambience.isPlaying()) ambience.play();
    }

    public void dispose() {
        if (ambience != null) {
            ambience.stop();
            ambience.dispose();
            ambience = null;
        }
    }
}
