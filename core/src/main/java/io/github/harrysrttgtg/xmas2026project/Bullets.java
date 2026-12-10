package io.github.harrysrttgtg.xmas2026project;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Bullets {
    private float[][] BulletsList = new float[100][4];

    /*
    * Organised like this:
    *
    * BulletsList
    *   [0]
    *       [0] = 1 if free, 0 if taken.
    *       [1] = PositionX
    *       [2] = PositionY
    *       [3] = Direction
    * */

    public Bullets() {
        for (float[] bullet : BulletsList) {
            bullet[0] = 1;
        }
    }

    public void CreateNewBullet(float PlayerX, float PlayerY, boolean ShootingRight) {
        int FoundSlot = -1;

        for (int i = 0; i < BulletsList.length; i++) {

            if (BulletsList[i][0] == 1) {
                FoundSlot = i;
                break;
            }
        }

        // No available slots
        if (FoundSlot == -1) {
            return;
        }

        BulletsList[FoundSlot][0] = 0;
        BulletsList[FoundSlot][1] = PlayerX;
        BulletsList[FoundSlot][2] = PlayerY;
        BulletsList[FoundSlot][3] = ShootingRight ? 600f : -600f;
    }

    public void UpdateAllBullets(float delta) {
        for (int BulletNumber = 0; BulletNumber < BulletsList.length; BulletNumber++) {

            // Skip unused bullet slots
            if (BulletsList[BulletNumber][0] == 1) {
                continue;
            }

            if (BulletsList[BulletNumber][1] >= 1280f) {
                BulletsList[BulletNumber][0] = 1;
                BulletsList[BulletNumber][1] = 0;
                BulletsList[BulletNumber][2] = 0;
                BulletsList[BulletNumber][3] = 0;
                return;
            } else {
                BulletsList[BulletNumber][1] += BulletsList[BulletNumber][3] * delta;
            }
        }
    }

    public float[][] GetBulletsList() {return BulletsList; }
}
