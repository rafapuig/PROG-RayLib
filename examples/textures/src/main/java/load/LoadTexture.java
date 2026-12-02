import static com.raylib.Colors.RAYWHITE;
import static com.raylib.Colors.WHITE;
import static com.raylib.Raylib.*;
import static org.bytedeco.javacpp.Loader.extractResource;

final int SCREEN_HEIGHT = 1080;
final int SCREEN_WIDTH = SCREEN_HEIGHT * 16 / 9;

void main() throws IOException {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Cargar una textura");
    final int frameRate = GetMonitorRefreshRate(1);
    SetTargetFPS(frameRate);

    //IO.println(System.getProperty("user.dir"));

    //Texture texture = LoadTexture("examples/textures/build/resources/main/character.png");
    //Texture texture = LoadTexture("examples/textures/resources/character.png");
    //File file = extractResource("character.png", null,"raylib-",".png");

    //File file = extractResource("character.png", null,null,null);
    //Texture texture = LoadTexture(file.getAbsolutePath());

    Texture texture = AssetManager.loadTexture("character.png");

    while (!WindowShouldClose()) {
        BeginDrawing();
        ClearBackground(RAYWHITE);
        DrawTexture(texture, 0, 0, WHITE);
        EndDrawing();
    }
    CloseWindow();

}

