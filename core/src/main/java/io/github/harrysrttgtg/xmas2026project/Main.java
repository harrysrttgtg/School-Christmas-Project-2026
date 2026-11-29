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
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        players.UpdatePlayer(Gdx.graphics.getDeltaTime());

        batch.begin();
        batch.draw(bottomPlatform,0f, 0f, 1280f, 50f);
        batch.draw(bottomPlatform, 50f, 125f, 400f, 25f);
        batch.draw(bottomPlatform, 470f, 225f, 300f, 25f);

        batch.draw(player,  players.GetPlayerX(), players.GetPlayerY(), 50f, 50f);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        player.dispose();
    }
}
