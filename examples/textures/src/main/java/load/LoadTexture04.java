import org.bytedeco.javacpp.Loader;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

final int SCALE = 8;
final int SCREEN_HEIGHT = 1080;
final int SCREEN_WIDTH = SCREEN_HEIGHT * 16 / 9;

void main() throws IOException {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Ejemplo de carga de textura desde imagen con escalado");
    SetTargetFPS(GetMonitorRefreshRate(GetCurrentMonitor()));

    // Cargar una imagen en la memoria de la CPU (RAM)
    File file = Loader.cacheResource("NPC_test.png");
    Image image = LoadImage(file.getAbsolutePath());

    ImageResizeNN(image, image.width() * SCALE, image.height() * SCALE);

    // Carga las texturas desde la carpeta de recursos del módulo
    Texture texture = LoadTextureFromImage(image);
    UnloadImage(image);

    while (!WindowShouldClose()) {
        BeginDrawing();
        ClearBackground(LIGHTGRAY);
        DrawTexture(texture, 0, 0, WHITE);
        EndDrawing();
    }
    // Las texturas se descargan de la GPU cuando termina el programa
    UnloadTexture(texture);
    CloseWindow();
}