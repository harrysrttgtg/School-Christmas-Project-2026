package io.github.harrysrttgtg.xmas2026project;

import java.util.concurrent.ThreadLocalRandom;

public class Enemies {
    private float[][] CurrentEnemies = new float[4][8];

    private float NumberOfEnemies = 0f;
    private int Kills = 0;

    /*

        CurrentEnemies
            [0]
                [0] Used
                [1] Current X
                [2] Current Y
                [3] Next X
                [4] Next Y
                [5] SpeedX
                [6] SpeedY
                [7] Alive

     */

    public void CreateNewEnemy() {
        NumberOfEnemies += 1;
        System.out.println("SPAWNING NEW ENEMY");
        System.out.println(NumberOfEnemies);

        int FoundSlot = -1;

        for (int i = 0; i < 4; i++) {
            if (CurrentEnemies[i][0] == 0f) {
                FoundSlot = i;
                break;
            }
        }
        // No available slots
        if (FoundSlot == -1) {
            return;
        }

        CurrentEnemies[FoundSlot][0] = 1f;
        CurrentEnemies[FoundSlot][1] = 700f;
        CurrentEnemies[FoundSlot][2] = 515f;
        CurrentEnemies[FoundSlot][3] = 700f;
        CurrentEnemies[FoundSlot][4] = 515f;
        CurrentEnemies[FoundSlot][7] = 1f;
    }

    public void HandleMovement(float delta, int SlotNumber) {

        float CurrentX = CurrentEnemies[SlotNumber][1];
        float CurrentY = CurrentEnemies[SlotNumber][2];

        float TargetX = CurrentEnemies[SlotNumber][3];
        float TargetY = CurrentEnemies[SlotNumber][4];

        float DeltaX = Math.abs(TargetX - CurrentX);
        float DeltaY = Math.abs(TargetY - CurrentY);

        if (DeltaX < 0.01f && DeltaY < 0.01f) {

            // Create new waypoints
            CurrentEnemies[SlotNumber][1] = TargetX;
            CurrentEnemies[SlotNumber][2] = TargetY;

            float NewTargetX = ThreadLocalRandom.current().nextFloat(50f, 1200f);
            float NewTargetY = ThreadLocalRandom.current().nextFloat(10f, 690f);

            CurrentEnemies[SlotNumber][3] = NewTargetX;
            CurrentEnemies[SlotNumber][4] = NewTargetY;

            float MovementX = NewTargetX - TargetX;
            float MovementY = NewTargetY - TargetY;

            float Duration = 4.0f + ThreadLocalRandom.current().nextFloat();

            CurrentEnemies[SlotNumber][5] = MovementX / Duration;
            CurrentEnemies[SlotNumber][6] = MovementY / Duration;

            return;
        }

        // Continue moving towards the destination
        float NewX = CurrentX + CurrentEnemies[SlotNumber][5] * delta;
        float NewY = CurrentY + CurrentEnemies[SlotNumber][6] * delta;

        // Prevent overshooting the destination
        if (TargetX >= CurrentX) {
            NewX = Math.min(NewX, TargetX);
        } else {
            NewX = Math.max(NewX, TargetX);
        }

        if (TargetY >= CurrentY) {
            NewY = Math.min(NewY, TargetY);
        } else {
            NewY = Math.max(NewY, TargetY);
        }

        CurrentEnemies[SlotNumber][1] = NewX;
        CurrentEnemies[SlotNumber][2] = NewY;
    }

    public void HandleEachFrame(float delta, float[][] BulletList) {
        if (NumberOfEnemies > 0f) {

            // Check if hit by bullet (Player killing enemy)
            for (int i = 0; i < BulletList.length; i++) {
                for (int x = 0; x < 4; x++) {

                    float DistanceX = Math.abs(BulletList[i][1] - CurrentEnemies[x][1]);
                    float DistanceY = Math.abs(BulletList[i][2] - CurrentEnemies[x][2]);

                    if (DistanceX < 30f && DistanceY < 30f) {

                        if (!(CurrentEnemies[x][7] == 1)) {
                            break;
                        }

                        // Mark enemy as dead
                        CurrentEnemies[x][7] = 0;

                        // Clear enemy data
                        for (int y = 0; y < 7; y++) {
                            CurrentEnemies[x][y] = 0f;
                        }

                        NumberOfEnemies--;
                        Kills++;

                        System.out.println("Enemy Killed!");
                        System.out.println(NumberOfEnemies);

                        break;
                    }
                }
            }

            // Update Positions

            for (int i = 0; i < 4; i++) {
                if (CurrentEnemies[i][0] == 1f) {
                    HandleMovement(delta, i);
                }
            }

        } else {
            // No Enemies Left, Spawn More:

            // Clears All Data
            for (int i = 0; i < 4; i++) {
                for (int x = 0; x < 8; x++) {
                    CurrentEnemies[i][x] = 0f;
                }
            }
            // Spawn
            for (int i = 0; i < 4; i++) {
                CreateNewEnemy();
            }
        }
    }

    public float[][] GetEnemyList() {return CurrentEnemies; }

    public int GetKills() {
        return Kills;
    }
}
