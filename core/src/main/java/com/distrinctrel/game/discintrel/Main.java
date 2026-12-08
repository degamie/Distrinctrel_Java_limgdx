package com.distrinctrel.game.discintrel;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.distrinctrel.game.discintrel.Controller.DistrinctrelController;
//import com.libgdx.discintrel.Service.DistcintrelService;

//import static com.distrinctrel.game.discintrel.Controller.DistrinctrelController.distrinctrelService;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game   {
    DistrinctrelController controller=new DistrinctrelController();

//    DistcintrelController.create();
    @Override
    public void create() {
        setScreen(new FirstScreen());
        controller.create();
    }
    public void updateLogic(float delta) {
        controller.updateLogic(delta);
    }

    public void nextLevel() {
        controller.create();
    }
    @Override
    public void resize(int width, int height) {
        controller.resize(width,height);
    }
    @Override
    public void pause() {
        controller.pause();
    }
    @Override
    public void resume() {
        controller.resume();
    }


    @Override
    public void dispose() {
        controller.dispose();
    }
}

