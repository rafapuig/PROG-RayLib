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

record Coordinate(int vertical, int horizontal) {
}

final Coordinate[] one = {
        new Coordinate(MIDDLE, CENTER)
};

final Coordinate[] two = {
        new Coordinate(TOP, RIGHT),
        new Coordinate(BOTTOM, LEFT)
};

final Coordinate[] three = {
        new Coordinate(TOP, RIGHT),
        new Coordinate(MIDDLE, CENTER),
        new Coordinate(BOTTOM, LEFT)
};

final Coordinate[] four = {
        new Coordinate(TOP, LEFT),
        new Coordinate(TOP, RIGHT),
        new Coordinate(BOTTOM, LEFT),
        new Coordinate(BOTTOM, RIGHT)
};

final Coordinate[] five = {
        new Coordinate(TOP, LEFT),
        new Coordinate(TOP, RIGHT),
        new Coordinate(MIDDLE, CENTER),
        new Coordinate(BOTTOM, LEFT),
        new Coordinate(BOTTOM, RIGHT)
};

final Coordinate[] six = {
        new Coordinate(TOP, LEFT),
        new Coordinate(TOP, RIGHT),
        new Coordinate(MIDDLE, LEFT),
        new Coordinate(MIDDLE, RIGHT),
        new Coordinate(BOTTOM, LEFT),
        new Coordinate(BOTTOM, RIGHT)
};

final Coordinate[][] diceFacesDots = {one, two, three, four, five, six};


void main() {
    SetConfigFlags(FLAG_VSYNC_HINT);
    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "introPOO.Dice Roll");

    // Dice properties
    float dicePosX = SCREEN_WIDTH / 2f;
    float dicePosY = SCREEN_HEIGHT / 2f;
    float diceSize = SCREEN_HEIGHT / 2f;
    final float diceDotRatio = 1 / 10f;
    final float space = 0.25f;

    // Inicializar el dado
    Random random = new Random();

    // Dice roll
    int diceFace = random.nextInt(6) + 1;

    while (!WindowShouldClose()) {
        if (IsMouseButtonPressed(MOUSE_BUTTON_LEFT)) {
            int last = diceFace;
            do {
                // Dice roll !DRY
                diceFace = random.nextInt(6) + 1;
            } while (last == diceFace);
            IO.println("Dice Face " + diceFace);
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

        Coordinate[] faceDotsCoords = diceFacesDots[diceFace - 1];

        for (int i = 0; i < faceDotsCoords.length; i++) {
            // Draw dot
            float horizontalOffset = faceDotsCoords[i].horizontal * space * diceSize;
            float verticalOffset = faceDotsCoords[i].vertical * space * diceSize;

            float dotX = dicePosX - horizontalOffset;
            float dotY = dicePosY - verticalOffset;

            float diceDotRadius = diceSize * diceDotRatio;

            DrawCircle((int) dotX, (int) dotY, diceDotRadius, BLACK);
        }

        EndDrawing();
    }

    CloseWindow();
}