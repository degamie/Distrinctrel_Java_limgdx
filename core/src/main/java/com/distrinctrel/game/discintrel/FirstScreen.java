//WID(11/12/2026)(Distrinctrel(FirstScreen))(Implementation)
package com.distrinctrel.game.discintrel;

import com.badlogic.gdx.Screen;

/** First screen of the application. Displayed after the application is created. */
public class FirstScreen  extends Main implements Screen{
    Main main;
    public FirstScreen() {
        this.main=main;
    }

    @Override
    public void show() {
        main.create();
    }

    @Override
    public void render(float delta) {
      main.render();
    }

    @Override
    public void resize(int width, int height) {
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;

        main.resize(width,height);
        // Resize your screen here. The parameters represent the new window size.
    }

    @Override
    public void pause() {
      main.pause();
    }

    @Override
    public void resume() {
        main.resume();
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
     main.dispose();
    }
}
