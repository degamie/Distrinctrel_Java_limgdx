package com.distrinctrel.game.discintrel;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.distrinctrel.game.discintrel.Controller.DistrinctrelController;
import com.libgdx.discintrel.Service.DistcintrelService;

import static com.distrinctrel.game.discintrel.Controller.DistrinctrelController.distrinctrelService;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game   {
    DistrinctrelController controller;

//    DistcintrelController.create();
    @Override
    public void create() {
        setScreen(new FirstScreen());
        controller.create();
    }
    public void updatelogic(float delta) {
        controller.updatelogic(delta);
    }


}

