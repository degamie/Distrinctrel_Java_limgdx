///WID(31/12/2026)(Sarthak Mittal)(Repository)(Update#level)
package com.distrinctrel.game.discintrel.Repository;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.distrinctrel.game.discintrel.entity.DisitrinctEntity;
//import com.libgdx.discintrel.entity.DisitrinctEntity;

//import javafx.scene.Group;
//import javafx.scene.shape.Rectangle;
//import javafx.stage.Stage;

import javax.swing.*;

public interface DisitrinctrelRepository  {
    void updatebylevel(int level);
    void existsbysquirrel(Stage squirrel);
    void updatesquirel(Stage squirrel);
    void setsquirel(Stage squirrel);
    void existsbyentity(DisitrinctEntity entity);
    void updatebyentity(DisitrinctEntity entity);
    void setEntity(DisitrinctEntity entity);

    public DisitrinctEntity entity = new DisitrinctEntity();
//public interface DisitrinctrelRepository extends DisitrinctEntity {
    public void update();

    void resetnut();

    void showfinishLine();

    void updatelevel();
    public void nextlevel();
    public void showFinishLine();
    public void resetnut(Rectangle nut);
    public DisitrinctEntity distrinctrelentity = null;
    public void updateStats();
    public GroupLayout.Group loadModel(String resourcepath);
    public void start(Stage stage);
    public void loadSqurrielmdl(Stage stage);
    public  void loadLeafmdl(Stage leaf);
    public  void loadStemmdl(Stage stem);
}
//    URL stem= distrinctentity.getResource("/images/mdl/stem_alpha.fbx");
//    DisitrinctEntity distrinctentity = null;
//    //Properties
//    public double speed = 3.0;
//    public int score = 0;
//    public int level = 1;
//    public final int GOAL_SCORE = 5;
//
////    public Rectangle squirrel = new Rectangle();
////    public Rectangle nut = new Rectangle();
////    public Rectangle finishLine = new Rectangle();
////    public Text statsDisplay = new Text();
//
//    // Track active keys to allow diagonal movement
//    public Set<KeyCode> activeKeys = new HashSet<>();
//    public disitrinctRepository repo = null;
//    public <Stage> void animateWind(Stage stage);
//    public DisitrinctEntity entities = null;

//}
