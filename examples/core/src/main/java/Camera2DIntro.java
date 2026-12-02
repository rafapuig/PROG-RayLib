import static com.raylib.Colors.*;
import static com.raylib.Helpers.newVector2;
import static com.raylib.Raylib.*;


final int SCREEN_HEIGHT = 720;
final int SCREEN_WIDTH = SCREEN_HEIGHT * 16 / 9;

void main() {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Camera 2D Intro");
    SetTargetFPS(GetMonitorRefreshRate(GetCurrentMonitor()));

    final int playerSize = 50 * 2;
    final int playerSpeed = 4;

    Rectangle player = new Rectangle()
            .x(400)
            .y(280)
            .width(playerSize)
            .height(playerSize);

    Rectangle building = new Rectangle()
            .x(200)
            .y(180)
            .width(playerSize * 5)
            .height(playerSize * 2);

    Camera2D camera = new Camera2D()
            // Punto 0,0 para la cámara (centro de player)
            .target(newVector2(player.x() + playerSize / 2f, player.y() + playerSize / 2f))
            // En que punto de la pantalla pintar el 0,0 (en medio)
            .offset(newVector2(SCREEN_WIDTH / 2f, SCREEN_HEIGHT / 2f))
            // Con qué nivel de escala
            .zoom(1.f)
            // Y rotación en grados clockwise
            .rotation(0f);

    while (!WindowShouldClose()) {

        // Update
        if (IsKeyDown(KEY_RIGHT)) player.x(player.x() + playerSpeed);
        if (IsKeyDown(KEY_LEFT)) player.x(player.x() - playerSpeed);

        // La cámara sigue al player
        camera.target()
                .x(player.x() + playerSize / 2f)
                .y(player.y() + playerSize / 2f);

        double zoom;
        zoom = Math.exp(Math.log(camera.zoom() + GetMouseWheelMove() * 0.1f));
        zoom = !Double.isNaN(zoom) ? zoom : 0.0f;
        zoom = Math.clamp(zoom, 0.1f, 3.0f);
        camera.zoom((float) zoom);


        BeginDrawing();
        ClearBackground(DARKGRAY);

        BeginMode2D(camera);
        DrawRectangleRec(building, GOLD);
        DrawRectangleRec(player, RED);
        EndMode2D();

        EndDrawing();
    }

    CloseWindow();

}