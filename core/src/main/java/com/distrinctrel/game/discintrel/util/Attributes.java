//WID(10/12/2026)(Sarthak Mittal)(Degamiesign)(Attributes)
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


    public static final String BACKGROUND_PATH = "distrinctrel_background.jpeg";
    public static final String SQUIRREL_PATH = "assets/mdl/sprites/Squirel_img.png";
    public static final String NUT_PATH = "mdl/sprites/nuts.jpg";
    Main main;
    void setMain(Main main){this.main=main;}
    public Texture backgroundTexture = new Texture(Gdx.files.internal("assets/distrinctrel_background.jpeg"));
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
