package io.github.harrysrttgtg.xmas2026project;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Graphics;

///// TODO: FIX

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;

    private Players players;
    private Platforms platforms;

    private Texture player;
    private Texture bottomPlatform;

    private final static float PlayerWidth = 50f;
    private final static float PlayerHeight = 50f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        player = new Texture("Player.png");
        bottomPlatform = new Texture("Bottomplatform.png");

        players = new Players();
        platforms = new Platforms();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        players.UpdatePlayer(Gdx.graphics.getDeltaTime());

        batch.begin();

        // Platforms

        batch.draw(bottomPlatform,0f, 0f, 1280f, 50f);

       float[][] PlatformList = platforms.GetPlatformData();

       for (int i = 0; i < 2; i++) { // This should loop same amount of times as the array is length.
            batch.draw(bottomPlatform, PlatformList[i][0], PlatformList[i][1], PlatformList[i][2], PlatformList[i][3]);
            System.out.println(i);
       }

       batch.draw(player,  players.GetPlayerX(), players.GetPlayerY(), 50f, 50f);
       batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        player.dispose();
        bottomPlatform.dispose();
    }
}
