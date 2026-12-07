import java.util.Locale;

import static com.raylib.Helpers.newColor;
import static com.raylib.Raylib.*;

// Registro que representa a un jugador de la clasificación
record PlayerScore(
        String name,
        int score,
        int minutes,
        int seconds,
        double accuracy
) {}

        final int SCREEN_WIDTH = 1080;
        final int SCREEN_HEIGHT = 720;

        // Colores
        final Color BACKGROUND = newColor(12, 16, 28, 255);
        final Color PANEL_COLOR = newColor(24, 32, 50, 255);
        final Color HEADER_COLOR = newColor(40, 55, 80, 255);
        final Color TEXT_COLOR = newColor(220, 230, 245, 255);
        final Color MUTED_COLOR = newColor(130, 150, 175, 255);
        final Color GOLD_COLOR = newColor(255, 195, 40, 255);
        final Color GREEN_COLOR = newColor(60, 230, 140, 255);

        // Clasificación de jugadores
        final PlayerScore[] leaderboard = {
                new PlayerScore("Shadow", 125000, 4, 32, 98.75),
                new PlayerScore("DragonSlayer", 98750, 5, 18, 94.50),
                new PlayerScore("PixelMaster", 87600, 6, 45, 89.25),
                new PlayerScore("NightWolf", 65400, 8, 7, 76.80),
                new PlayerScore("Rookie", 12850, 12, 51, 62.35)
        };

        void main() {

            InitWindow(SCREEN_WIDTH, SCREEN_HEIGHT, "Arcade High Scores");
            SetTargetFPS(60);

            Locale locale = Locale.forLanguageTag("es-ES");

            while (!WindowShouldClose()) {

                BeginDrawing();

                ClearBackground(BACKGROUND);

                // Título
                String title = "ARCADE CHAMPIONS";

                DrawText(
                        title,
                        (SCREEN_WIDTH - MeasureText(title, 48)) / 2,
                        55,
                        48,
                        GOLD_COLOR
                );

                String subtitle = "CLASIFICACION DE JUGADORES";

                DrawText(
                        subtitle,
                        (SCREEN_WIDTH - MeasureText(subtitle, 20)) / 2,
                        115,
                        20,
                        MUTED_COLOR
                );

                // Panel principal
                int panelX = 100;
                int panelY = 180;
                int panelWidth = 880;
                int panelHeight = 440;

                DrawRectangle(
                        panelX,
                        panelY,
                        panelWidth,
                        panelHeight,
                        PANEL_COLOR
                );

                // Cabecera de la tabla
                int headerY = panelY + 25;

                DrawRectangle(
                        panelX + 20,
                        headerY,
                        panelWidth - 40,
                        48,
                        HEADER_COLOR
                );

                DrawText("POS.", 145, headerY + 13, 20, TEXT_COLOR);
                DrawText("JUGADOR", 225, headerY + 13, 20, TEXT_COLOR);
                DrawText("PUNTUACION", 510, headerY + 13, 20, TEXT_COLOR);
                DrawText("PRECISION", 690, headerY + 13, 20, TEXT_COLOR);
                DrawText("TIEMPO", 855, headerY + 13, 20, TEXT_COLOR);

                // Filas de clasificación
                int rowY = headerY + 65;
                int rowHeight = 62;

                for (int i = 0; i < leaderboard.length; i++) {

                    PlayerScore player = leaderboard[i];

                    int currentY = rowY + i * rowHeight;

                    // Destacar al ganador
                    if (i == 0) {
                        DrawRectangle(
                                panelX + 20,
                                currentY - 5,
                                panelWidth - 40,
                                rowHeight - 2,
                                newColor(65, 55, 25, 255)
                        );
                    }

                    // Posición
                    String position = String.format("%02d", i + 1);

                    DrawText(
                            position,
                            145,
                            currentY + 12,
                            24,
                            i == 0 ? GOLD_COLOR : MUTED_COLOR
                    );

                    // Nombre del jugador
                    String playerName = String.format("%-15s", player.name());

                    DrawText(
                            playerName,
                            225,
                            currentY + 14,
                            21,
                            TEXT_COLOR
                    );

                    // Puntuación con separador de millares
                    String score = String.format(
                            locale,
                            "%,d",
                            player.score()
                    );

                    DrawText(
                            score,
                            510,
                            currentY + 14,
                            21,
                            TEXT_COLOR
                    );

                    // Porcentaje de precisión
                    String playerAccuracy = String.format(
                            locale,
                            "%.1f%%",
                            player.accuracy()
                    );

                    DrawText(
                            playerAccuracy,
                            690,
                            currentY + 14,
                            21,
                            GREEN_COLOR
                    );

                    // Tiempo en formato MM:SS
                    String time = String.format(
                            "%02d:%02d",
                            player.minutes(),
                            player.seconds()
                    );

                    DrawText(
                            time,
                            855,
                            currentY + 14,
                            21,
                            TEXT_COLOR
                    );
                }

                // Pie de pantalla
                String footer = "TOP 5 - TEMPORADA 2026";

                DrawText(
                        footer,
                        (SCREEN_WIDTH - MeasureText(footer, 18)) / 2,
                        650,
                        18,
                        MUTED_COLOR
                );

                EndDrawing();
            }

            CloseWindow();
        }