import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;
import static com.raylib.Raylib.CloseWindow;

final int MIN_RANDOM_VALUE = 1;
final int MAX_RANDOM_VALUE = 90;

final float ANIMATION_RATE = 2; // FPS
final float ANIMATION_DURATION = 1 / ANIMATION_RATE;

void main() {
    InitWindow(1280, 720, "Timing");
    SetTargetFPS(60);


    final float eventTime = ANIMATION_DURATION;
    float elapsedTime = 0.f;

    int randomValue = GetRandomValue(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);

    while (!WindowShouldClose()) {

        // Update
        elapsedTime += GetFrameTime();
        IO.println(elapsedTime);

        if (elapsedTime >= eventTime) {
            randomValue = GetRandomValue(MIN_RANDOM_VALUE, MAX_RANDOM_VALUE);
            elapsedTime -= eventTime;
        }


        // Draw
        BeginDrawing();
        ClearBackground(BLACK);

        DrawText(String.format("%d", randomValue), 540, 260, 200, LIGHTGRAY);

        DrawFPS(20, 20);

        EndDrawing();
    }

    CloseWindow();
}