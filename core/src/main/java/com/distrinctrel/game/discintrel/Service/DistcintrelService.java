// WID (30/12/2026) - Districtrel(Service(class))(Updating#Squirreltexture)
package com.distrinctrel.game.discintrel.Service;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.Texture.TextureFilter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.distrinctrel.game.discintrel.util.Attributes;
import com.libgdx.discintrel.util.SfxManager;
import org.w3c.dom.Text;

import java.io.File;

/** Main 2D game loop. All graphics and audio resources are created and
 * disposed on the LibGDX application thread. */
public class DistcintrelService implements ApplicationListener {
    void updatebysqurirreltexture(Texture squirrelTexture){
        getsquirrelTexture(squirrelTexture)+setSquirrelTexture(squirrelTexture)+1
    }

    private Texture getsquirrelTexture(Texture squirrelTexture) {
        return squirrelTexture;
    }

    void setSquirrelTexture(Texture squirrelTexture){this.squirrelTexture=squirrelTexture;}
    ApplicationListener applicationListener;
    public FileHandle fileHandle;
    void setapplicationlistener(ApplicationListener applicationListener){this.applicationListener=applicationListener;}
    void setfilehandle(FileHandle fileHandle){
        this.fileHandle=fileHandle;
    }
    private FileHandle getfilehandle(FileHandle fileHandle) {
        return fileHandle;
    }
    void updatefilehandle(FileHandle fileHandle){
        getfilehandle(fileHandle)+setFileHandle(fileHandle)+1;
    }



    void setSquirrelPath(String SQUIRREL_PATH){
        this.SQUIRREL_PATH=SQUIRREL_PATH;
    }
    public static final String BACKGROUND_PATH = "distrinctrel_background.jpeg";
    public static final String SQUIRREL_PATH = "mdl/sprites/Squirel_img.png";
    public static final String NUT_PATH = "mdl/sprites/nuts.jpg";
    void setFileHandle(FileHandle fileHandle){
        this.fileHandle=fileHandle;
    }

    // Declare without instantiating until create() runs
    private Attributes attributes;

    private static final int NUTS_TO_COLLECT = 5;

    private final SfxManager sfxManager = new SfxManager();

    public SpriteBatch batch=new SpriteBatch();
    public OrthographicCamera camera=new OrthographicCamera();
    public Texture squirrelTexture;
    public Texture nutTexture;
    public Texture backgroundTexture;
    public Sprite squirrelSprite;
    public Sprite nutSprite;
    public Sprite backgroundSprite;
    public BitmapFont font;

    public float speed = 300.0f;
    public int score = 0;
    public int level = 1;
    public boolean finishLineVisible = false;

    public DistcintrelService(OrthographicCamera camera) {
        this.camera=camera;
    }

    public DistcintrelService() {
    }

    public void init() {
        this.fileHandle = Gdx.files.internal(BACKGROUND_PATH);
    }

    @Override
    public void create() {
        // Safe to instantiate Attributes now that Gdx.files is initialized
        attributes = new Attributes();
        init();

        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        font = new BitmapFont();
        font.setColor(Color.WHITE);
        font.getData().setScale(1.35f);

        backgroundTexture = loadTexture(BACKGROUND_PATH);
        squirrelTexture = loadTexture(SQUIRREL_PATH);
        nutTexture = loadTexture(NUT_PATH);

        backgroundSprite = new Sprite(backgroundTexture);
        squirrelSprite = new Sprite(squirrelTexture);
        nutSprite = new Sprite(nutTexture);

        // Keep the source image proportions and use a modest player footprint.
        squirrelSprite.setSize(96.0f, 176.0f);
        nutSprite.setSize(44.0f, 44.0f);

        resize(Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        squirrelSprite.setPosition(
            (Gdx.graphics.getWidth() - squirrelSprite.getWidth()) * 0.5f,
            (Gdx.graphics.getHeight() - squirrelSprite.getHeight()) * 0.5f
        );
        resetNut();

        // Audio is optional; SfxManager handles devices without audio support.
        sfxManager.create();
    }

    private Texture loadTexture(String path) {
        Texture texture = new Texture(Gdx.files.internal(path));
        texture.setFilter(TextureFilter.Linear, TextureFilter.Linear);
        return texture;
    }

    @Override
    public void render() {
        // Clamp large frame deltas after window dragging or a debugger pause.
        float delta = Math.min(Gdx.graphics.getDeltaTime(), 1.0f / 20.0f);
        updateLogic(delta);

        Gdx.gl.glClearColor(0.035f, 0.055f, 0.04f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        camera.update();
        batch.setProjectionMatrix(camera.combined);
        batch.begin();
        backgroundSprite.draw(batch);
        nutSprite.draw(batch);
        squirrelSprite.draw(batch);

        font.draw(batch, "Score: " + score + " / " + NUTS_TO_COLLECT + "    Level: " + level,
            24.0f, Gdx.graphics.getHeight() - 24.0f);
        if (finishLineVisible) {
            font.draw(batch, "Five nuts collected! Reach the right edge to continue.",
                24.0f, 48.0f);
        }
        batch.end();
    }

    public void updateLogic(float delta) {
        if (squirrelSprite == null || nutSprite == null) {
            return;
        }

        float moveX = 0.0f;
        float moveY = 0.0f;
        if (Gdx.input.isKeyPressed(Keys.LEFT) || Gdx.input.isKeyPressed(Keys.A)) moveX -= 1.0f;
        if (Gdx.input.isKeyPressed(Keys.RIGHT) || Gdx.input.isKeyPressed(Keys.D)) moveX += 1.0f;
        if (Gdx.input.isKeyPressed(Keys.UP) || Gdx.input.isKeyPressed(Keys.W)) moveY += 1.0f;
        if (Gdx.input.isKeyPressed(Keys.DOWN) || Gdx.input.isKeyPressed(Keys.S)) moveY -= 1.0f;

        // Normalize diagonal movement so it is not faster than horizontal/vertical movement.
        Vector2 movement = new Vector2(moveX, moveY);
        if (movement.len2() > 1.0f) movement.nor();
        squirrelSprite.translate(movement.x * speed * delta, movement.y * speed * delta);
        keepPlayerInsideWindow();

        if (!finishLineVisible && overlapsNut()) {
            score++;
            speed += 20.0f;
            if (score >= NUTS_TO_COLLECT) {
                finishLineVisible = true;
                nutSprite.setPosition(-nutSprite.getWidth() * 2.0f, -nutSprite.getHeight() * 2.0f);
            } else {
                resetNut();
            }
        }

        if (finishLineVisible
            && squirrelSprite.getX() + squirrelSprite.getWidth() >= Gdx.graphics.getWidth() - 1.0f) {
            nextLevel();
        }
    }

    private boolean overlapsNut() {
        float squirrelCenterX = squirrelSprite.getX() + squirrelSprite.getWidth() * 0.5f;
        float squirrelCenterY = squirrelSprite.getY() + squirrelSprite.getHeight() * 0.5f;
        float nutCenterX = nutSprite.getX() + nutSprite.getWidth() * 0.5f;
        float nutCenterY = nutSprite.getY() + nutSprite.getHeight() * 0.5f;
        float collisionRadius = squirrelSprite.getWidth() * 0.28f + nutSprite.getWidth() * 0.5f;
        float dx = squirrelCenterX - nutCenterX;
        float dy = squirrelCenterY - nutCenterY;
        return dx * dx + dy * dy <= collisionRadius * collisionRadius;
    }

    private void keepPlayerInsideWindow() {
        float maxX = Math.max(0.0f, Gdx.graphics.getWidth() - squirrelSprite.getWidth());
        float maxY = Math.max(0.0f, Gdx.graphics.getHeight() - squirrelSprite.getHeight());
        squirrelSprite.setPosition(
            MathUtils.clamp(squirrelSprite.getX(), 0.0f, maxX),
            MathUtils.clamp(squirrelSprite.getY(), 0.0f, maxY)
        );
    }

    private void resetNut() {
        float maxX = Math.max(0.0f, Gdx.graphics.getWidth() - nutSprite.getWidth());
        float maxY = Math.max(0.0f, Gdx.graphics.getHeight() - nutSprite.getHeight());
        nutSprite.setPosition(MathUtils.random(0.0f, maxX), MathUtils.random(0.0f, maxY));
    }

    public void nextLevel() {
        level++;
        score = 0;
        speed += 50.0f;
        finishLineVisible = false;
        squirrelSprite.setPosition(
            (Gdx.graphics.getWidth() - squirrelSprite.getWidth()) * 0.5f,
            (Gdx.graphics.getHeight() - squirrelSprite.getHeight()) * 0.5f
        );
        resetNut();
    }

    @Override
    public void resize(int width, int height) {
        if (camera == null || width <= 0 || height <= 0) return;
        camera.setToOrtho(false, width, height);
        if (backgroundSprite != null && backgroundTexture != null) {
            // Cover the viewport without distorting the portrait forest image.
            float scale = Math.max(
                width / (float) backgroundTexture.getWidth(),
                height / (float) backgroundTexture.getHeight()
            );
            float drawWidth = backgroundTexture.getWidth() * scale;
            float drawHeight = backgroundTexture.getHeight() * scale;
            backgroundSprite.setBounds((width - drawWidth) * 0.5f,
                (height - drawHeight) * 0.5f, drawWidth, drawHeight);
        }
        if (squirrelSprite != null) keepPlayerInsideWindow();
    }

    @Override
    public void pause() {
        sfxManager.pause();
    }

    @Override
    public void resume() {
        sfxManager.resume();
    }

    @Override
    public void dispose() {
        sfxManager.dispose();
        if (batch != null) batch.dispose();
        if (font != null) font.dispose();
        if (backgroundTexture != null) backgroundTexture.dispose();
        if (squirrelTexture != null) squirrelTexture.dispose();
        if (nutTexture != null) nutTexture.dispose();
    }
}
