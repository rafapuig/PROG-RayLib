import java.time.LocalDateTime;

import static com.raylib.Colors.*;
import static com.raylib.Helpers.newColor;
import static com.raylib.Helpers.newVector2;
import static com.raylib.Raylib.*;

final int SCREEN_WIDTH = 1080;
final int SCREEN_HEIGHT = 720;

// Dimensiones de los dígitos
final int DIGIT_WIDTH = 100;
final int DIGIT_HEIGHT = 180;

// Geometría de los segmentos
final int SEGMENT_SIZE = 16;
final int SEGMENT_CUT = SEGMENT_SIZE / 2;

// Separación entre elementos
final int DIGIT_GAP = 22;
final int COLON_WIDTH = 24;

// Colores
final Color ON_COLOR = newColor(0, 255, 80, 255);
final Color OFF_COLOR = newColor(0, 35, 15, 255);

// Índices: 0=a, 1=b, 2=c, 3=d, 4=e, 5=f, 6=g
final boolean[][] DIGITS = {
        {true,  true,  true,  true,  true,  true,  false}, // 0
        {false, true,  true,  false, false, false, false}, // 1
        {true,  true,  false, true,  true,  false, true }, // 2
        {true,  true,  true,  true,  false, false, true }, // 3
        {false, true,  true,  false, false, true,  true }, // 4
        {true,  false, true,  true,  false, true,  true }, // 5
        {true,  false, true,  true,  true,  true,  true }, // 6
        {true,  true,  true,  false, false, false, false}, // 7
        {true,  true,  true,  true,  true,  true,  true }, // 8
        {true,  true,  true,  true,  false, true,  true }  // 9
};

void main() {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Reloj digital");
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
                         + 2 * COLON_WIDTH
                         + 7 * DIGIT_GAP;

        int startX = (SCREEN_WIDTH - totalWidth) / 2;
        int startY = (SCREEN_HEIGHT - DIGIT_HEIGHT) / 2;

        int x = startX;

        BeginDrawing();

        ClearBackground(BLACK);

        for (int i = 0; i < time.length(); i++) {

            char character = time.charAt(i);

            if (character == ':') {

                int colonX = x + COLON_WIDTH / 2;

                DrawCircle(
                        colonX,
                        startY + DIGIT_HEIGHT / 3,
                        6,
                        ON_COLOR
                );

                DrawCircle(
                        colonX,
                        startY + 2 * DIGIT_HEIGHT / 3,
                        6,
                        ON_COLOR
                );

                x += COLON_WIDTH;

            } else {

                int digit = character - '0';

                for (int segment = 0; segment < 7; segment++) {

                    Color color = DIGITS[digit][segment]
                            ? ON_COLOR
                            : OFF_COLOR;

                    switch (segment) {

                        // Segmentos horizontales: a, d, g
                        case 0, 3, 6 -> {

                            int sx = x + SEGMENT_SIZE / 2 + 4;
                            int sy;

                            int width = DIGIT_WIDTH - SEGMENT_SIZE - 8;
                            int height = SEGMENT_SIZE;
                            int cut = SEGMENT_CUT;

                            if (segment == 0) {
                                sy = startY;
                            } else if (segment == 3) {
                                sy = startY + DIGIT_HEIGHT - SEGMENT_SIZE;
                            } else {
                                sy = startY + (DIGIT_HEIGHT - SEGMENT_SIZE) / 2;
                            }

                            int middleY = sy + height / 2;

                            // Rectángulo central
                            DrawRectangle(
                                    sx + cut,
                                    sy,
                                    width - 2 * cut,
                                    height,
                                    color
                            );

                            // Punta izquierda
                            DrawTriangle(
                                    newVector2(sx, middleY),
                                    newVector2(sx + cut, sy + height),
                                    newVector2(sx + cut, sy),
                                    color
                            );

// Punta derecha
                            DrawTriangle(
                                    newVector2(sx + width, middleY),
                                    newVector2(sx + width - cut, sy),
                                    newVector2(sx + width - cut, sy + height),
                                    color
                            );
                        }

                        // Segmentos verticales: b, c, e, f
                        case 1, 2, 4, 5 -> {

                            int sx;
                            int sy;

                            int width = SEGMENT_SIZE;
                            int height = (DIGIT_HEIGHT - 3 * SEGMENT_SIZE) / 2;
                            int cut = SEGMENT_CUT;

                            if (segment == 1 || segment == 2) {
                                sx = x + DIGIT_WIDTH - SEGMENT_SIZE;
                            } else {
                                sx = x;
                            }

                            if (segment == 1 || segment == 5) {
                                sy = startY + SEGMENT_SIZE;
                            } else {
                                sy = startY + DIGIT_HEIGHT / 2 + SEGMENT_SIZE / 2;
                            }

                            int middleX = sx + width / 2;

                            // Rectángulo central
                            DrawRectangle(
                                    sx,
                                    sy + cut,
                                    width,
                                    height - 2 * cut,
                                    color
                            );

                            // Punta superior
                            DrawTriangle(
                                    newVector2(middleX, sy),
                                    newVector2(sx, sy + cut),
                                    newVector2(sx + width, sy + cut),
                                    color
                            );

// Punta inferior
                            DrawTriangle(
                                    newVector2(middleX, sy + height),
                                    newVector2(sx + width, sy + height - cut),
                                    newVector2(sx, sy + height - cut),
                                    color
                            );
                        }
                    }
                }

                x += DIGIT_WIDTH;
            }

            if (i < time.length() - 1) {
                x += DIGIT_GAP;
            }
        }

        EndDrawing();
    }

    CloseWindow();
}