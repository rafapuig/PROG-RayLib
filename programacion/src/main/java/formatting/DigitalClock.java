import java.time.LocalDateTime;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

final int SCREEN_WIDTH = 1080;
final int SCREEN_HEIGHT = 720;

final int TIME_FONT_SIZE = 120;
final int DATE_FONT_SIZE = 48;
final int DAY_FONT_SIZE = 36;

void main() {

    InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Digital Clock");
    SetTargetFPS(60);

    while (!WindowShouldClose()) {

        // Obtener la fecha y hora actuales
        LocalDateTime now = LocalDateTime.now();

        int hour = now.getHour();
        int minute = now.getMinute();
        int second = now.getSecond();

        int day = now.getDayOfMonth();
        int month = now.getMonthValue();
        int year = now.getYear();

        // Formatear la hora
        String time = String.format(
                "%02d:%02d:%02d",
                hour, minute, second
        );

        // Formatear la fecha
        String date = String.format(
                "%02d/%02d/%04d",
                day, month, year
        );

        // Obtener el nombre del día de la semana
        int dayOfWeek = now.getDayOfWeek().getValue();

        String dayName = switch (dayOfWeek) {
            case 1 -> "LUNES";
            case 2 -> "MARTES";
            case 3 -> "MIÉRCOLES";
            case 4 -> "JUEVES";
            case 5 -> "VIERNES";
            case 6 -> "SÁBADO";
            case 7 -> "DOMINGO";
            default -> "";
        };

        // Calcular las posiciones para centrar los textos
        int timeX = (SCREEN_WIDTH - MeasureText(time, TIME_FONT_SIZE)) / 2;
        int dateX = (SCREEN_WIDTH - MeasureText(date, DATE_FONT_SIZE)) / 2;
        int dayX = (SCREEN_WIDTH - MeasureText(dayName, DAY_FONT_SIZE)) / 2;

        BeginDrawing();

        ClearBackground(BLACK);

        // Dibujar la hora
        DrawText(
                time,
                timeX,
                220,
                TIME_FONT_SIZE,
                GREEN
        );

        // Dibujar la fecha
        DrawText(
                date,
                dateX,
                390,
                DATE_FONT_SIZE,
                RAYWHITE
        );

        // Dibujar el día de la semana
        DrawText(
                dayName,
                dayX,
                470,
                DAY_FONT_SIZE,
                LIGHTGRAY
        );

        EndDrawing();
    }

    CloseWindow();
}