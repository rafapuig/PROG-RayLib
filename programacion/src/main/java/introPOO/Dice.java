import static com.raylib.Colors.*;
import static com.raylib.Helpers.newRectangle;
import static com.raylib.Raylib.*;

final int SCREEN_HEIGHT = 1080;
final int SCREEN_WIDTH = SCREEN_HEIGHT * 16 / 9;

// Vertical alignments
final int TOP = -1;
final int MIDDLE = 0;
final int BOTTOM = 1;

// Horizontal alignments
final int LEFT = -1;
final int CENTER = 0;
final int RIGHT = 1;

void main() {
    SetConfigFlags(FLAG_VSYNC_HINT);
    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "introPOO.Dice Roll");

    // Inicializar el dado
    Random random = new Random();

    // Dice properties
    float dicePosX = SCREEN_WIDTH / 2f;
    float dicePosY = SCREEN_HEIGHT / 2f;
    float diceSize = SCREEN_HEIGHT / 2f;
    final float diceDotRatio = 1 / 10f;
    final float space = 0.25f;

    // Dice roll
    int diceFace = random.nextInt(6) + 1;

    while (!WindowShouldClose()) {
        if (IsMouseButtonPressed(MOUSE_BUTTON_LEFT)) {
            int last = diceFace;
            do {
                // Dice roll !DRY
                diceFace = random.nextInt(6) + 1;
            } while (last == diceFace);
            IO.println("introPOO.Dice Face " + diceFace);
        }

        BeginDrawing();
        ClearBackground(SKYBLUE);

        // Draw Dice Background
        float posX = dicePosX - diceSize / 2;
        float posY = dicePosY - diceSize / 2;
        float roundness = .2f;
        Rectangle rectangle = newRectangle(posX, posY, diceSize, diceSize);
        DrawRectangleRounded(
                rectangle,
                roundness, 0, WHITE);
        DrawRectangleRoundedLinesEx(
                rectangle,
                roundness, 0, 4, BLACK);

        // Draw dice face


        // Para cada combinación de posición donde pintar un punto del dado
        for (int i = TOP; i <= BOTTOM; i++) {
            for (int j = LEFT; j <= RIGHT; j++) {

                boolean mustDrawLeftTopDot =
                        i == TOP && j == LEFT && diceFace >= 4;

                boolean mustDrawRightTopDot =
                        i == TOP && j == RIGHT && diceFace != 1;

                boolean mustDrawLeftCenterDot =
                        i == MIDDLE && j == LEFT && diceFace == 6;

                boolean mustDrawMiddleCenterDot =
                        i == MIDDLE && j == CENTER && diceFace % 2 == 1;

                boolean mustDrawRightCenterDot =
                        i == MIDDLE && j == RIGHT && diceFace == 6;

                boolean mustDrawLeftBottomDot =
                        i == BOTTOM && j == LEFT && diceFace >= 2;

                boolean mustDrawRightBottomDot =
                        i == BOTTOM && j == RIGHT && diceFace >= 4;

                if (mustDrawLeftTopDot || mustDrawRightTopDot ||
                    mustDrawLeftCenterDot || mustDrawMiddleCenterDot || mustDrawRightCenterDot ||
                    mustDrawLeftBottomDot || mustDrawRightBottomDot) {
                    // Draw dot
                    float horizontalOffset = j * space * diceSize;
                    float verticalOffset = i * space * diceSize;

                    float dotX = dicePosX -  horizontalOffset;
                    float dotY = dicePosY - verticalOffset;

                    float diceDotRadius = diceSize * diceDotRatio;

                    DrawCircle((int) dotX, (int) dotY, diceDotRadius, BLACK);
                }
            }
        }

        EndDrawing();
    }
    CloseWindow();
}