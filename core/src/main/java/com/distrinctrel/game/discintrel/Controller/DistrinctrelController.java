// WID (30/12/2026) - Districtrel desktop game controller(Class)(increaseLogic)
package com.distrinctrel.game.discintrel.Controller;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.distrinctrel.game.discintrel.Service.DistcintrelService;


public class  DistrinctrelController extends DistcintrelService implements ApplicationListener{
    void increaselogic(float delta){
        delta+=updateLogic(1);
    }
    public DistcintrelService distrinctrelService=new DistcintrelService();
//    public DistrinctrelController(DistcintrelService distrinctrelService){
//        this.distrinctrelService=distrinctrelService;
//    }
//
//    public DistrinctrelController() {
//
//    }

    //    public void updatelogic(float delta);
    @Override
    public void create(){
        distrinctrelService.create();
    }
    @Override
    public void updateLogic(float delta){
        distrinctrelService.updateLogic(delta);
    }
    @Override
    public void nextLevel() {
        distrinctrelService.create();
    }
    @Override
    public void resize(int width, int height) {
        distrinctrelService.resize(width,height);
    }
    @Override
    public void pause() {
        distrinctrelService.pause();
    }
    @Override
    public void resume() {
        distrinctrelService.resume();
    }


    @Override
    public void dispose() {
        distrinctrelService.dispose();
    }

}



//    @Override
//    public void resetNut() {
//        distrinctrelService.();
//    }

