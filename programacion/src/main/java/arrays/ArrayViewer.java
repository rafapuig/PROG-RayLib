import static com.raylib.Colors.BLACK;
import static com.raylib.Colors.RAYWHITE;
import static com.raylib.Helpers.newRectangle;
import static com.raylib.Raylib.*;

final int SCREEN_HEIGHT = 1080;
final int SCREEN_WIDTH = SCREEN_HEIGHT * 16 / 9;

final int ITEM_PADDING = 15;
final int MARGIN = 16; // Margen izquierdo = derecho

void main() {
    SetConfigFlags(FLAG_VSYNC_HINT);
    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Visor de arrays");

    final int SIZE = 20; // Tamaño del array
    //int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9}; //new int[SIZE];
    int[] numbers = new int[SIZE];

    // Generar los números del array
    Random random = new Random();
    for (int i = 0; i < numbers.length; i++) {
        numbers[i] = random.nextInt(99) + 1;
    }

    final int totalPadding = (numbers.length - 1) * ITEM_PADDING;
    final int totalWidth = GetScreenWidth() - totalPadding - MARGIN * 2;
    final float itemSize = (float) totalWidth / numbers.length;
    final int leftMargin = GetScreenWidth() - totalWidth - totalPadding - MARGIN;

    // Items centrados verticalmente
    final float itemY = (GetScreenHeight() - itemSize) / 2f;

    // Tamaño de la fuente un 65% del tamaño de la casilla
    final int fontSize = (int) (itemSize * .65f);

    while (!WindowShouldClose()) {
        BeginDrawing();
        ClearBackground(BLACK);

        for (int i = 0; i < numbers.length; i++) {

            // Posición X de la casilla del item i-esimo del array
            float itemX = leftMargin + i * (ITEM_PADDING + itemSize);

            Rectangle rectangle = newRectangle(itemX, itemY, itemSize, itemSize);
            DrawRectangleLinesEx(rectangle, 1, RAYWHITE);

            // Dibujar el número i-esimo dentro del rectángulo
            String numberText = numbers[i] + ""; //String.format("%d", numbers[i]);
            int textWidth = MeasureText(numberText, fontSize);

            float textX = itemX + (itemSize - textWidth) / 2f;
            float textY = itemY + (itemSize - fontSize) / 2f;

            DrawText(numberText, (int) textX, (int) textY, fontSize, RAYWHITE);
        }

        EndDrawing();
    }

    CloseWindow();
}
