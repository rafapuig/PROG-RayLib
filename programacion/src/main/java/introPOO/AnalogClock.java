import java.time.LocalDateTime;

import static com.raylib.Colors.*;
import static com.raylib.Helpers.*;
import static com.raylib.Raylib.*;

final int SCREEN_HEIGHT = 1080;
final int SCREEN_WIDTH = SCREEN_HEIGHT;

final int CENTER_X = SCREEN_WIDTH / 2;
final int CENTER_Y = SCREEN_HEIGHT / 2;

final float CLOCK_RADIUS = SCREEN_HEIGHT / 2.5f;

final float HOUR_HAND_LENGTH = CLOCK_RADIUS / 2;
final float MINUTE_HAND_LENGTH = CLOCK_RADIUS  * 3 / 4;
final float SECOND_HAND_LENGTH = CLOCK_RADIUS * 3.4f / 4;

final int DEGREES_PER_HOUR = 360 / 12;
final int DEGREES_PER_MINUTE = 360 / 60;
final int DEGREES_PER_SECOND = 360 / 60;

void main() {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Reloj analógico");
    SetTargetFPS(GetMonitorRefreshRate(GetCurrentMonitor()));

    while (!WindowShouldClose()) {

        // Obtener la hora actual
        LocalDateTime now = LocalDateTime.now();

        int hour = now.getHour();
        int minute = now.getMinute();
        double second = now.getSecond() + now.getNano() / 1_000_000_000.0;

        // Calcular los ángulos de las agujas
        double hourAngle = Math.toRadians(
                (hour % 12 + minute / 60.0) * DEGREES_PER_HOUR - 90
        );

        double minuteAngle = Math.toRadians(
                (minute + second / 60.0) * DEGREES_PER_MINUTE - 90
        );

        double secondAngle = Math.toRadians(
                second * DEGREES_PER_SECOND - 90
        );

        // Calcular las coordenadas de los extremos
        int hourX = CENTER_X + (int) (Math.cos(hourAngle) * HOUR_HAND_LENGTH);
        int hourY = CENTER_Y + (int) (Math.sin(hourAngle) * HOUR_HAND_LENGTH);

        int minuteX = CENTER_X + (int) (Math.cos(minuteAngle) * MINUTE_HAND_LENGTH);
        int minuteY = CENTER_Y + (int) (Math.sin(minuteAngle) * MINUTE_HAND_LENGTH);

        int secondX = CENTER_X + (int) (Math.cos(secondAngle) * SECOND_HAND_LENGTH);
        int secondY = CENTER_Y + (int) (Math.sin(secondAngle) * SECOND_HAND_LENGTH);

        BeginDrawing();

        ClearBackground(DARKBROWN);

        // Dibujar la esfera
        DrawCircle(CENTER_X, CENTER_Y, CLOCK_RADIUS, GRAY);
        DrawCircleLinesEx(newVector2(CENTER_X, CENTER_Y), CLOCK_RADIUS, 8f, DARKGRAY);

        // Dibujar las doce marcas horarias
        for (int i = 0; i < 12; i++) {

            double angle = Math.toRadians(i * DEGREES_PER_HOUR - 90);

            int innerX = CENTER_X + (int) (Math.cos(angle) * (CLOCK_RADIUS - CLOCK_RADIUS / 10));
            int innerY = CENTER_Y + (int) (Math.sin(angle) * (CLOCK_RADIUS - CLOCK_RADIUS / 10));

            int outerX = CENTER_X + (int) (Math.cos(angle) * (CLOCK_RADIUS - CLOCK_RADIUS / 30));
            int outerY = CENTER_Y + (int) (Math.sin(angle) * (CLOCK_RADIUS - CLOCK_RADIUS / 30));

            DrawLineEx(
                    newVector2(innerX, innerY),
                    newVector2(outerX, outerY),
                    6,
                    DARKGRAY
            );
        }

        // Dibujar la aguja horaria
        DrawLineEx(
                newVector2(CENTER_X, CENTER_Y),
                newVector2(hourX, hourY),
                14,
                BLACK
        );

        // Dibujar la aguja minutera
        DrawLineEx(
                newVector2(CENTER_X, CENTER_Y),
                newVector2(minuteX, minuteY),
                9,
                BLUE
        );

        // Dibujar la aguja segundera
        DrawLineEx(
                newVector2(CENTER_X, CENTER_Y),
                newVector2(secondX, secondY),
                3,
                RED
        );

        // Dibujar el eje central
        DrawCircle(CENTER_X, CENTER_Y, 15, DARKGRAY);
        DrawCircle(CENTER_X, CENTER_Y, 7, RED);

        EndDrawing();
    }

    CloseWindow();
}