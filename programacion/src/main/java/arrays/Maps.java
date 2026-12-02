import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;


final int FREE = 0;
final int WALL = 1;
final int START = 2;
final int FINISH = 3;

final int[][] map = {
        {2, 0, 0, 1, 0, 0, 0},
        {1, 1, 0, 1, 0, 1, 0},
        {0, 0, 0, 0, 0, 1, 0},
        {0, 1, 1, 1, 0, 0, 0},
        {0, 0, 0, 1, 1, 1, 0},
        {1, 1, 0, 0, 0, 0, 3}
};

final int TILE_SIZE = 128;

void main() {

    int rows = map.length;
    int cols = map[0].length;

    InitWindow(cols * TILE_SIZE, rows * TILE_SIZE, "Mapas");

    while (!WindowShouldClose()) {
        BeginDrawing();
        ClearBackground(DARKBLUE);

        for (int row = 0; row < map.length; row++) {
            for (int col = 0; col < map[row].length; col++) {

                int x = col * TILE_SIZE;
                int y = row * TILE_SIZE;
                int size = TILE_SIZE;

                Color color = switch (map[row][col]) {
                    case FREE -> RAYWHITE;
                    case WALL -> DARKBROWN;
                    case START -> GREEN;
                    case FINISH -> RED;
                    default -> BLACK;
                };

                DrawRectangle(x, y, size, size, color);
                DrawRectangleLines(x, y, size, size, SKYBLUE);
            }
        }
        EndDrawing();
    }

    CloseWindow();
}
