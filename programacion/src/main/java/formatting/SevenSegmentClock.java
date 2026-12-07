import java.time.LocalDateTime;

import static com.raylib.Colors.*;
import static com.raylib.Helpers.newColor;
import static com.raylib.Raylib.*;

final int SCREEN_WIDTH = 1080;
final int SCREEN_HEIGHT = 500;

final int DIGIT_WIDTH = 70;
final int DIGIT_HEIGHT = 130;

final int SEGMENT_SIZE = 12;
final int DIGIT_GAP = 15;

final int COLON_WIDTH = 20;



Color ON = newColor(0, 255, 80, 255);
Color OFF = newColor(0, 45, 20, 255);

void main() {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Digital Clock - Seven Segment Display");
    SetTargetFPS(60);

    while (!WindowShouldClose()) {

        LocalDateTime now = LocalDateTime.now();

        String time = String.format(
                "%02d:%02d:%02d",
                now.getHour(),
                now.getMinute(),
                now.getSecond()
        );

        int totalWidth = 6 * DIGIT_WIDTH
                         + 6 * DIGIT_GAP
                         + 2 * COLON_WIDTH;

        int startX = (SCREEN_WIDTH - totalWidth) / 2;
        int startY = (SCREEN_HEIGHT - DIGIT_HEIGHT) / 2;

        BeginDrawing();

        ClearBackground(BLACK);

        int x = startX;

        for (int i = 0; i < time.length(); i++) {

            char character = time.charAt(i);

            if (character == ':') {

                DrawCircle(x + COLON_WIDTH / 2, startY + 40, 6, ON);
                DrawCircle(x + COLON_WIDTH / 2, startY + 90, 6, ON);

                x += COLON_WIDTH + DIGIT_GAP;

            } else {

                int digit = character - '0';

                // Segmentos de cada dígito
                boolean a = digit != 1 && digit != 4;
                boolean b = digit != 5 && digit != 6;
                boolean c = digit != 2;
                boolean d = digit != 1 && digit != 4 && digit != 7;
                boolean e = digit == 0 || digit == 2 || digit == 6 || digit == 8;
                boolean f = digit != 1 && digit != 2 && digit != 3 && digit != 7;
                boolean g = digit != 0 && digit != 1 && digit != 7;

                // Segmento A
                DrawRectangle(x + SEGMENT_SIZE, startY,
                        DIGIT_WIDTH - 2 * SEGMENT_SIZE, SEGMENT_SIZE,
                        a ? ON : OFF);

                // Segmento B
                DrawRectangle(x + DIGIT_WIDTH - SEGMENT_SIZE, startY + SEGMENT_SIZE,
                        SEGMENT_SIZE, DIGIT_HEIGHT / 2 - SEGMENT_SIZE,
                        b ? ON : OFF);

                // Segmento C
                DrawRectangle(x + DIGIT_WIDTH - SEGMENT_SIZE, startY + DIGIT_HEIGHT / 2,
                        SEGMENT_SIZE, DIGIT_HEIGHT / 2 - SEGMENT_SIZE,
                        c ? ON : OFF);

                // Segmento D
                DrawRectangle(x + SEGMENT_SIZE, startY + DIGIT_HEIGHT - SEGMENT_SIZE,
                        DIGIT_WIDTH - 2 * SEGMENT_SIZE, SEGMENT_SIZE,
                        d ? ON : OFF);

                // Segmento E
                DrawRectangle(x, startY + DIGIT_HEIGHT / 2,
                        SEGMENT_SIZE, DIGIT_HEIGHT / 2 - SEGMENT_SIZE,
                        e ? ON : OFF);

                // Segmento F
                DrawRectangle(x, startY + SEGMENT_SIZE,
                        SEGMENT_SIZE, DIGIT_HEIGHT / 2 - SEGMENT_SIZE,
                        f ? ON : OFF);

                // Segmento G
                DrawRectangle(x + SEGMENT_SIZE, startY + DIGIT_HEIGHT / 2 - SEGMENT_SIZE / 2,
                        DIGIT_WIDTH - 2 * SEGMENT_SIZE, SEGMENT_SIZE,
                        g ? ON : OFF);

                x += DIGIT_WIDTH + DIGIT_GAP;
            }
        }

        EndDrawing();
    }

    CloseWindow();
}