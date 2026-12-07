// WID (7/12/2026) - Districtrel desktop game controller(interface)
package com.distrinctrel.game.discintrel.Controller;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.libgdx.discintrel.Service.DistcintrelService;

public interface DistrinctrelController {
    public DistcintrelService distrinctrelService=new DistcintrelService();
    public void updatelogic(float delta);
    void create();

}
