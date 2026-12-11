package io.github.harrysrttgtg.xmas2026project;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.Graphics;

import java.awt.*;
import java.util.Arrays;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

///// TODO: FIX

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private BitmapFont font;

    private Players players;
    private Platforms platforms;
    private Bullets bullets;
    private Enemies enemies;

    private Texture player;
    private Texture bottomPlatform;
    private Texture bulletsTexture;
    private Texture enemyTexture;

    private final static float PlayerWidth = 50f;
    private final static float PlayerHeight = 50f;

    @Override
    public void create() {
        batch = new SpriteBatch();
        font = new BitmapFont();

        player = new Texture("Player.png");
        bottomPlatform = new Texture("Bottomplatform.png");
        bulletsTexture = new Texture("Bullet.png");
        enemyTexture = new Texture("enemy.png");

        players = new Players();
        platforms = new Platforms();
        bullets = new Bullets();
        enemies = new Enemies();
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f);

        float[][] PlatformList = platforms.GetPlatformData();

        bullets.UpdateAllBullets(Gdx.graphics.getDeltaTime());
        float[][] BulletsList = bullets.GetBulletsList();

        enemies.HandleEachFrame(Gdx.graphics.getDeltaTime(), BulletsList);
        float[][] EnemiesList = enemies.GetEnemyList();

        players.UpdatePlayer(Gdx.graphics.getDeltaTime(), PlatformList, bullets);
        boolean Alive = players.IsAlive(EnemiesList);

        if (Alive) {
            batch.begin();

            // Platforms

            batch.draw(bottomPlatform,0f, 0f, 1280f, 50f);

            // Bullets

            for (int i = 0; i < 4; i++) { // This should loop same amount of times as the array is length.
                batch.draw(bottomPlatform, PlatformList[i][0], PlatformList[i][1], PlatformList[i][2], PlatformList[i][3]);
            }

            for (int i = 0; i < BulletsList.length; i++) {

                // Skip unused slots
                if (BulletsList[i][0] == 1f) {
                    continue;
                }

                batch.draw(bulletsTexture,
                    BulletsList[i][1], BulletsList[i][2],
                    15f, 15f
                );
            }

            // Enemies
            for (int i = 0; i < 4; i++) {
                if (EnemiesList[i][0] == 1f) {
                    batch.draw(enemyTexture,
                        EnemiesList[i][1], EnemiesList[i][2],
                        50f, 50f
                    );
                }
            }

            batch.draw(player,  players.GetPlayerX(), players.GetPlayerY(), 50f, 50f);
            batch.end();
        } else {

            String Kills = "SCORE: " + String.valueOf(enemies.GetKills());

            // If player is DEAD
            batch.begin();

            font.draw(batch, "YOU HAVE DIED", 0,600);
            font.draw(batch, Kills, 0, 500);

            font.setColor(Color.WHITE);
            font.getData().setScale(2f);

            batch.end();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        player.dispose();
        bottomPlatform.dispose();
        bulletsTexture.dispose();
        font.dispose();
    }
}
