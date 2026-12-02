import org.bytedeco.javacpp.Loader;

import static com.raylib.Colors.*;
import static com.raylib.Helpers.newRectangle;
import static com.raylib.Raylib.*;

final int SCREEN_HEIGHT = 1080;
final int SCREEN_WIDTH = SCREEN_HEIGHT * 16 / 9;

void main() throws IOException {

    SetConfigFlags(FLAG_WINDOW_RESIZABLE);
    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Ejemplo de escalado de pantalla virtual 2 - con tamaño de imagen");
    SetTargetFPS(GetMonitorRefreshRate(GetCurrentMonitor()));

    Texture texture = LoadTexture(Loader.cacheResource("Overworld.png").getAbsolutePath());
    final int virtualHeight = texture.height();
    final int virtualWidth = texture.width();

    Vector2 position = Vector2Zero();

    RenderTexture renderTexture = LoadRenderTexture(virtualWidth, virtualHeight);

    while (!WindowShouldClose()) {

        if(IsKeyPressed(KEY_F11)) {
            ToggleFullscreen();
        }

        BeginTextureMode(renderTexture);
        ClearBackground(LIGHTGRAY);

        DrawTextureV(texture, position, WHITE);

        EndTextureMode();

        // Calcular el factor de escala
        float scale = Math.min(
                (float) GetScreenWidth() / virtualWidth,
                (float) GetScreenHeight() / virtualHeight
        );

        // Calcular las dimensiones de destino
        // manteniendo la relación de aspecto
        float width = virtualWidth * scale;
        float height = virtualHeight * scale;

        // Centrar la pantalla virtual
        float x = (GetScreenWidth() - width) / 2;
        float y = (GetScreenHeight() - height) / 2;

        /**
         * Dibujar en el framebuffer (la pantalla)
         */
        BeginDrawing();
        ClearBackground(BLACK);

        /**
         * El eje vertical se invierte al dibujar un RenderTexture.
         * Por eso utilizamos -virtualHeight en el rectángulo source.
         * Es necesario para que la imagen aparezca correctamente orientada
         */
        DrawTexturePro(
                renderTexture.texture(),
                newRectangle(0, 0, virtualWidth, -virtualHeight), // source
                newRectangle(x, y, width, height),  // destination
                Vector2Zero(), // origin
                0f, // rotation
                WHITE // tint
        );

        EndDrawing();
    }
    UnloadTexture(texture);
    CloseWindow();
}