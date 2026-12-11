package io.github.harrysrttgtg.xmas2026project;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;

import java.lang.ref.PhantomReference;
import java.lang.reflect.Array;

// NOTICE //
// This code here below is based/inspired on code I writen earlier this month!

public class Players {

    // Variables

    private boolean Alive = true;

    private float PlayerX = 10;
    private float PlayerY = 60;

    private float MoveSpeed = 250f;
    private static final float Gravity = 900f;
    private static final  float JumpHeight = 600f; // may adjust in the future depending on factors like platform height and stuff :)

    private float VelocityY = 0f;
    private boolean Grounded = false; // boolean is equal to if the player is touching the ground or not
    private static final float BottomPlatformHeight = 50;

    private boolean ShootingRight = true;

    private float BulletCooldown = 0.1f;

    // Followed tutorial for this method here:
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

    public void UpdatePlayer(float delta, float[][] PlatformsList, Bullets bullets) {

        float Movement = 0f;

        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            Movement -= 1f;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            Movement += 1f;
        }

        // Shooting Logic //
        if (Gdx.input.isKeyJustPressed(Input.Keys.G)) {
            if (ShootingRight) {
                ShootingRight = false;
            } else {
                ShootingRight = true;
            }
        }

        if (Gdx.input.isKeyPressed(Input.Keys.F) && BulletCooldown <= 0f) {
            bullets.CreateNewBullet(PlayerX, PlayerY, ShootingRight);
            BulletCooldown = 0.05f;
        } else {
            BulletCooldown -= delta;
        }

        PlayerX += Movement * MoveSpeed * delta;

        // JUMPING/HORIZONTAL MOVEMENT

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || Gdx.input.isKeyJustPressed(Input.Keys.W) || Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            if (Grounded) {
                VelocityY = JumpHeight;
                Grounded = false;
            } else {
                VelocityY = (JumpHeight / 2);
                Grounded = false;
            }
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
                    float PlatformLeft = CurrentPlatform[0];
                    float PlatformRight = CurrentPlatform[0] + (CurrentPlatform[2]);

                    // Check whether the player crossed the platform's top.
                    if (PreviousY >= PlatformTop && PlayerY <= PlatformTop) {

                        // Check whether the player overlaps the platform horizontally.
                        if (PlayerX >= PlatformLeft && PlayerX <= PlatformRight) {
                            PlayerY = PlatformTop;
                            VelocityY = 0f;
                            Grounded = true;
                            break;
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
        } else {
            // Logic for player walking off the side of a platform.
            if (!HasSupport(PlatformsList)) {
                Grounded = false;
            }
        }
    }

    public float GetPlayerX() {
        return PlayerX;
    }
    public float GetPlayerY() {
        return PlayerY;
    }

    public boolean IsAlive(float[][] EnemyList) {
        for (int i = 0; i < 4; i++) {
            float DistanceX = Math.abs(EnemyList[i][1] - PlayerX);
            float DistanceY = Math.abs(EnemyList[i][2] - PlayerY);

            if (DistanceX < 30f && DistanceY < 30f) {
                Alive = false;
            }
        }

        return Alive;
    }
}
