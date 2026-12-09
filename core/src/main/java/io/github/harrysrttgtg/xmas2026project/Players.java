package io.github.harrysrttgtg.xmas2026project;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import java.lang.ref.PhantomReference;
import java.lang.reflect.Array;

// NOTICE //
// This code here below is based/inspired on code I writen earlier this month!

public class Players {

    // Variables
    private float PlayerX = 10;
    private float PlayerY = 60;

    private float MoveSpeed = 250f;
    private static final float Gravity = 900f;
    private static final  float JumpHeight = 700f; // may adjust in the future depending on factors like platform height and stuff :)

    private float VelocityY = 0f;
    private boolean Grounded = false; // boolean is equal to if the player is touching the ground or not
    private static final float BottomPlatformHeight = 50;
    // I will add logic later to identify if the player is grounded or not??

    public void UpdatePlayer(float delta, float[][] PlatformsList) {

        float Movement = 0f;

        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            Movement -= 1f;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            Movement += 1f;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            System.out.println("A pressed");
        }

        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            System.out.println("D pressed");
        }

        PlayerX += Movement * MoveSpeed * delta;

        // JUMPING/HORIZONTAL MOVEMENT

        if (Grounded && (Gdx.input.isKeyPressed(Input.Keys.SPACE) || Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP))) {
            VelocityY = JumpHeight;
            Grounded = false;
        }

        if (!Grounded) {
            float PreviousY = PlayerY;

            VelocityY -= Gravity * delta;
            PlayerY += VelocityY * delta;


            // Check for landing on the bottom platform

            if (VelocityY < 0.0f) {
                for (int i = 0; i < 4; i++) {
                    float[] CurrentPlatform = PlatformsList[i];
                    if (PreviousY >= ((CurrentPlatform[4] / 2f) + CurrentPlatform[2])
                        && PlayerY <= ((CurrentPlatform[4] / 2f) + CurrentPlatform[2])) {

                        PlayerY = BottomPlatformHeight;
                        VelocityY = 0f;
                        Grounded = true;
                    }
                }
            }
        }

    }

    public float GetPlayerX() {
        return PlayerX;
    }
    public float GetPlayerY() {
        return PlayerY;
    }
}
