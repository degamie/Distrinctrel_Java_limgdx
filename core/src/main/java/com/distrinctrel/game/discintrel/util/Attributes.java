//WID(23/12/2026)(Sarthak Mittal)(Degamiesign)(Attributes)(Orthorgaphic Camera(Update)
package com.distrinctrel.game.discintrel.util;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.distrinctrel.game.discintrel.Main;
import com.badlogic.gdx.Gdx.*;

public class Attributes {
    void updatebycamera(OrthographicCamera camera){
        getcamera(camera)+setCamera(camera)+1;
    }
    private OrthographicCamera getcamera(OrthographicCamera camera) {
        return camera;
    }




    Main main;
    void setCamera(OrthographicCamera camera){this.camera=camera;}
    void setMain(Main main){this.main=main;}

    public SpriteBatch batch;
    public OrthographicCamera camera;
    void setspeed(int speed){
        this.speed=speed;
    }

    // Sprites & Textures
    public Texture squirrelTexture, nutTexture;
    public Sprite squirrelSprite, nutSprite;
    // Game Logic
    public float speed = 300.0f; // Pixels per second
    public int score = 0;
    public int level = 1;
    public boolean finishLineVisible = false;
    public float getSpeed(float speed){return speed;}

    public BitmapFont font;
    public SpriteBatch getBatch(SpriteBatch batch){return batch;}
}
