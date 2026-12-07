# 1. Código de referencia: Arcade High Scores

```java
import java.util.Locale;

import static com.raylib.Colors.*;
import static com.raylib.Raylib.*;

final int SCREEN_WIDTH = 1080;
final int SCREEN_HEIGHT = 720;

// Colores
final Color BACKGROUND = new Color(12, 16, 28, 255);
final Color PANEL_COLOR = new Color(24, 32, 50, 255);
final Color HEADER_COLOR = new Color(40, 55, 80, 255);
final Color TEXT_COLOR = new Color(220, 230, 245, 255);
final Color MUTED_COLOR = new Color(130, 150, 175, 255);
final Color GOLD_COLOR = new Color(255, 195, 40, 255);
final Color GREEN_COLOR = new Color(60, 230, 140, 255);

// Datos de la clasificación
final String[] players = {
    "Shadow",
    "DragonSlayer",
    "PixelMaster",
    "NightWolf",
    "Rookie"
};

final int[] scores = {
    125000,
    98750,
    87600,
    65400,
    12850
};

final int[] minutes = {
    4, 5, 6, 8, 12
};

final int[] seconds = {
    32, 18, 45, 7, 51
};

final double[] accuracy = {
    98.75,
    94.50,
    89.25,
    76.80,
    62.35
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

        for (int i = 0; i < players.length; i++) {

            int currentY = rowY + i * rowHeight;

            // Destacar al ganador
            if (i == 0) {
                DrawRectangle(
                    panelX + 20,
                    currentY - 5,
                    panelWidth - 40,
                    rowHeight - 2,
                    new Color(65, 55, 25, 255)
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
            String playerName = String.format("%-15s", players[i]);

            DrawText(
                playerName,
                225,
                currentY + 14,
                21,
                TEXT_COLOR
            );

            // Puntuación con separador de millares
            String score = String.format(locale, "%,d", scores[i]);

            DrawText(
                score,
                510,
                currentY + 14,
                21,
                TEXT_COLOR
            );

            // Porcentaje de precisión con un decimal
            String playerAccuracy = String.format(
                locale,
                "%.1f%%",
                accuracy[i]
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
                minutes[i],
                seconds[i]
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
```

# 2. Enunciado: Arcade High Scores

## Objetivo

Desarrollar una pantalla de clasificación para un videojuego arcade utilizando Jaylib.

La aplicación mostrará los resultados de los cinco mejores jugadores, incluyendo su puntuación, precisión y tiempo empleado.

El objetivo principal es practicar el formateo de cadenas de caracteres mediante `String.format()` y utilizar esos textos para construir una interfaz gráfica organizada.

## 1. Configuración de la ventana

Crea una aplicación gráfica con Jaylib que abra una ventana de 1080 × 720 píxeles.

Utiliza un fondo oscuro y establece una frecuencia de actualización de 60 FPS.

La interfaz deberá contener:

- Un título principal en la parte superior.
- Un subtítulo debajo del título.
- Un panel central con la clasificación.
- Un pequeño texto informativo en la parte inferior.

## 2. Datos de la clasificación

La clasificación estará formada por cinco jugadores.

Almacena la información mediante los siguientes arrays:

- Un array de nombres de jugadores.
- Un array de puntuaciones.
- Un array con los minutos empleados.
- Un array con los segundos empleados.
- Un array con los porcentajes de precisión.

Utiliza los siguientes datos:

| Jugador | Puntuación | Tiempo | Precisión |
|---|---:|---:|---:|
| Shadow | 125000 | 04:32 | 98,75 |
| DragonSlayer | 98750 | 05:18 | 94,50 |
| PixelMaster | 87600 | 06:45 | 89,25 |
| NightWolf | 65400 | 08:07 | 76,80 |
| Rookie | 12850 | 12:51 | 62,35 |

## 3. Título y subtítulo

Muestra el título `ARCADE CHAMPIONS` centrado horizontalmente.

Utiliza un tamaño de fuente de 48 píxeles y un color destacado.

Debajo, muestra el subtítulo `CLASIFICACION DE JUGADORES`, con un tamaño de fuente menor y un color más discreto.

Para calcular la posición horizontal de ambos textos, utiliza `MeasureText()`.

## 4. Panel de clasificación

Dibuja un panel rectangular en la zona central de la ventana.

Dentro del panel, crea una cabecera con las siguientes columnas:

- POS.
- JUGADOR.
- PUNTUACION.
- PRECISION.
- TIEMPO.

Debajo de la cabecera, representa las cinco filas correspondientes a los jugadores.

Cada fila deberá mostrar:

- La posición del jugador en la clasificación.
- Su nombre.
- Su puntuación.
- Su porcentaje de precisión.
- El tiempo empleado.

Utiliza diferentes colores para distinguir los encabezados, los datos y el primer clasificado.

Destaca visualmente la primera posición mediante un fondo de color diferente.

## 5. Formateo de textos

Utiliza `String.format()` para preparar los textos que se mostrarán en pantalla.

Debes aplicar los siguientes formatos:

### Posición

Representa la posición con dos cifras, añadiendo un cero a la izquierda cuando sea necesario.

Ejemplos:

- `01`
- `02`
- `05`

Utiliza `%02d`.

### Nombre del jugador

Reserva una anchura mínima de 15 caracteres para el nombre del jugador y alinéalo a la izquierda.

Utiliza `%-15s`.

### Puntuación

Representa las puntuaciones utilizando separadores de millares.

Por ejemplo:

- `125.000`
- `98.750`
- `12.850`

Utiliza `%,d` y configura un `Locale` español para el formateo.

### Precisión

Representa la precisión con un único decimal y añade el símbolo `%`.

Por ejemplo:

- `98,8%`
- `94,5%`
- `62,4%`

Utiliza `%.1f%%`.

Recuerda que el símbolo `%` tiene un significado especial dentro de las cadenas de formato. Para mostrarlo literalmente debes escribir `%%`.

### Tiempo

Representa el tiempo en formato `MM:SS`, utilizando dos cifras para los minutos y dos para los segundos.

Ejemplos:

- `04:32`
- `08:07`
- `12:51`

Utiliza `%02d:%02d`.

## 6. Distribución gráfica

Calcula las posiciones de los diferentes elementos para que las columnas queden alineadas.

Utiliza coordenadas diferentes para cada columna y procura mantener una separación suficiente entre ellas.

Emplea `MeasureText()` cuando necesites calcular la anchura de un texto para centrarlo o alinearlo.

No utilices imágenes externas ni fuentes adicionales.

## 7. Pie de pantalla

Añade en la parte inferior de la ventana el texto:

`TOP 5 - TEMPORADA 2026`

Debe aparecer centrado horizontalmente y utilizar un tamaño de fuente menor que el título principal.

## 8. Ampliaciones opcionales

Una vez terminada la aplicación, puedes incorporar las siguientes mejoras:

1. **Cambio de temporada:** muestra un número de temporada diferente.
2. **Jugador destacado:** añade una pequeña estrella o medalla junto al primer clasificado.
3. **Récord absoluto:** muestra la puntuación máxima conseguida en la historia del juego.
4. **Diferentes formatos numéricos:** permite cambiar entre el formato español y el formato internacional mediante distintos objetos `Locale`.
5. **Más estadísticas:** incorpora el número de enemigos derrotados, monedas obtenidas o nivel alcanzado.
6. **Alineación dinámica:** utiliza `MeasureText()` para alinear los valores numéricos a la derecha de sus respectivas columnas.

## Requisitos

- Utilizar Jaylib para toda la representación gráfica.
- Utilizar arrays para almacenar los datos de los jugadores.
- Utilizar un bucle para recorrer la clasificación.
- Utilizar `String.format()` para preparar los textos.
- Utilizar diferentes especificadores de formato.
- Utilizar `Locale` para controlar la representación de los números.
- Utilizar `MeasureText()` para calcular la posición de los textos cuando sea necesario.
- Mantener el código dentro del programa principal, sin crear métodos propios.