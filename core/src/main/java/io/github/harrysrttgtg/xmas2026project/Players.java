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

    // I followed a tutorial for these first two methods!!!
    private float FindLandingHeight(
        float PreviousY,
        float CurrentY,
        float[][] PlatformsList) {
        float LandingY = Float.NEGATIVE_INFINITY;

        if (PreviousY >= BottomPlatformHeight
            && CurrentY <= BottomPlatformHeight) {

            LandingY = BottomPlatformHeight;
        }

        if (PlatformsList != null) {
            for (float[] Platform : PlatformsList) {

                if (Platform == null || Platform.length < 4) {
                    continue;
                }

                float PlatformTop = Platform[1] + Platform[3];
                if (PreviousY >= PlatformTop && CurrentY <= PlatformTop) {
                    // Does the player's hitbox overlap the platform?
                    if (overlapsHorizontally(Platform[0], Platform[2])) {
                        // Keep the highest platform crossed.
                        LandingY = Math.max(LandingY, PlatformTop);
                    }
                }
            }
        }

        if (LandingY == Float.NEGATIVE_INFINITY) {
            return Float.NaN;
        }

        return LandingY;
    }

    private boolean HasSupport(float[][] PlatformsList) {

        // Check the bottom platform first.
        if (Math.abs(PlayerY - BottomPlatformHeight) <= 0.5f) {
            return true;
        }

        // Check every other platform.
        if (PlatformsList != null) {
            for (float[] Platform : PlatformsList) {

                if (Platform == null || Platform.length < 4) {
                    continue;
                }

                float PlatformTop = Platform[1] + Platform[3];
                if (Math.abs(PlayerY - PlatformTop) <= 0.5f
                    && overlapsHorizontally(Platform[0], Platform[2])) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean overlapsHorizontally(float PlatformX, float PlatformWidth) {

        float PlayerLeft = PlayerX - (25f / 2f);
        float PlayerRight = PlayerX + (25f / 2f);

        float PlatformLeft = PlatformX - (PlatformWidth / 2f);
        float PlatformRight = PlatformX + (PlatformWidth / 2f);

        return PlayerRight > PlatformLeft && PlayerLeft < PlatformRight;
    }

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
                    float PlatformTop = CurrentPlatform[1] + (CurrentPlatform[3]);
                    float PlatformLeft = CurrentPlatform[0] - (CurrentPlatform[2] / 2f);
                    float PlatformRight = CurrentPlatform[0] + (CurrentPlatform[2] / 2f);

                    // Check whether the player crossed the platform's top.
                    if (PreviousY >= PlatformTop && PlayerY <= PlatformTop) {

                        // Check whether the player overlaps the platform horizontally.
                        if (PlayerX >= PlatformLeft && PlayerX <= PlatformRight) {
                            PlayerY = PlatformTop;
                            VelocityY = 0f;
                            Grounded = true;
                           // break;
                        }
                    }
                }

                // Bottom platform collision.
                if (!Grounded && PreviousY >= BottomPlatformHeight
                    && PlayerY <= BottomPlatformHeight) {
                    PlayerY = BottomPlatformHeight;
                    VelocityY = 0f;
                    Grounded = true;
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
