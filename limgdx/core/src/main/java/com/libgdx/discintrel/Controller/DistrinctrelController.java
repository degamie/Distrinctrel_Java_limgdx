// WID (01/04/2026) - Districtrel desktop game controller
package com.libgdx.discintrel.Controller;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.libgdx.discintrel.Service.DistcintrelService;

public class DistrinctrelController {
    public DistcintrelService distrinctrelService=new DistcintrelService();

    Stage stage=new Stage();




    //    @Override
    public void setDistrinctrelService(DistcintrelService distrinctrelService) {
        this.distrinctrelService = distrinctrelService;
    }

    public DistcintrelService getDistrinctrelService() {
        return distrinctrelService;
    }

    public void loadSquirelMdl(Stage stage){
        this.stage=stage;}

}
