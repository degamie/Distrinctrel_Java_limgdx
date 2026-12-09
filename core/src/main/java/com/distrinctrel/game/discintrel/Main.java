package com.distrinctrel.game.discintrel;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.distrinctrel.game.discintrel.Controller.DistrinctrelController;
//import com.libgdx.discintrel.Service.DistcintrelService;

//import static com.distrinctrel.game.discintrel.Controller.DistrinctrelController.distrinctrelService;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
//public class Main extends Game   {
public class Main extends ApplicationAdapter{
    DistrinctrelController controller=new DistrinctrelController();

//    DistcintrelController.create();
    @Override
    public void create() {
        controller.create();
    }
//        setScreen(new FirstScreen());


//    public void setScreen(FirstScreen firstScreen) {
//        this.firstScreen=firstScreen;
//    }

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

