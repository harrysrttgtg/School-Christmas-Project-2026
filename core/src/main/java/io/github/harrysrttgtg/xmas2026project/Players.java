package io.github.harrysrttgtg.xmas2026project;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

public class Players {

    // Variables
    private float PlayerX = 10;
    private float PlayerY = 40;

    private float MoveSpeed = 250f;
    private static final float Gravity = 900f;
    private static final  float JumpHeight = 500f; // may adjust in the future depending on factors like platform height and stuff :)

    private float VelocityY = 0f;
    private boolean Grounded = false; // boolean is equal to if the player is touching the ground or not
    // I will add logic later to identify if the player is grounded or not??

    public void UpdatePlayer(float delta) {

        float Movement = 0f;

        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            Movement -= 1f;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            Movement += 1f;
        }

        PlayerX += Movement * MoveSpeed * delta;



    }

    public float GetPlayerX() {
        return PlayerX;
    }
    public float GetPlayerY() {
        return PlayerY;
    }
}
