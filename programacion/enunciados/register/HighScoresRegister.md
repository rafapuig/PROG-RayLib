# Práctica: Arcade High Scores con registros

## Objetivo

Retomar la aplicación Arcade High Scores desarrollada anteriormente y modificar su implementación para utilizar registros (`record`) en la representación de los jugadores.

En la primera versión utilizamos varios arrays paralelos para almacenar los datos de cada jugador. En esta nueva versión agruparemos toda esa información en un único tipo de dato.

Mantendremos la misma interfaz gráfica y las mismas funcionalidades, pero cambiaremos la organización de los datos.

## 1. Definición del registro PlayerScore

Define un registro llamado `PlayerScore` que represente a un jugador de la clasificación.

Cada jugador debe almacenar la siguiente información:

| Componente | Tipo | Descripción |
|---|---|---|
| `name` | `String` | Nombre del jugador |
| `score` | `int` | Puntuación obtenida |
| `minutes` | `int` | Minutos empleados |
| `seconds` | `int` | Segundos empleados |
| `accuracy` | `double` | Porcentaje de precisión |

La definición del registro deberá realizarse fuera del método `main`.

## 2. Datos de la clasificación

Crea un array de registros `PlayerScore` que contenga los cinco jugadores de la clasificación.

Utiliza los siguientes datos:

| Jugador | Puntuación | Tiempo | Precisión |
|---|---:|---:|---:|
| Shadow | 125000 | 04:32 | 98,75 |
| DragonSlayer | 98750 | 05:18 | 94,50 |
| PixelMaster | 87600 | 06:45 | 89,25 |
| NightWolf | 65400 | 08:07 | 76,80 |
| Rookie | 12850 | 12:51 | 62,35 |

Cada posición del array deberá contener un registro con toda la información correspondiente a un jugador.

## 3. Configuración de la ventana

Crea una ventana de 1080 × 720 píxeles utilizando Jaylib.

Establece una frecuencia de actualización de 60 FPS y utiliza un fondo oscuro.

La interfaz deberá conservar la distribución de la práctica anterior:

- Título principal.
- Subtítulo.
- Panel central con la clasificación.
- Pie de pantalla.

## 4. Cabecera de la clasificación

Dentro del panel central, dibuja una cabecera con las siguientes columnas:

- POS.
- JUGADOR.
- PUNTUACION.
- PRECISION.
- TIEMPO.

Utiliza un fondo diferente para destacar la cabecera.

## 5. Representación de los jugadores

Recorre el array de registros mediante un bucle.

En cada iteración, obtén el registro correspondiente y utiliza sus componentes para mostrar la información del jugador.

Cada fila deberá mostrar:

- Su posición en la clasificación, con dos cifras.
- Su nombre.
- Su puntuación, con separadores de millares.
- Su porcentaje de precisión, con un decimal.
- El tiempo empleado, en formato `MM:SS`.

Destaca visualmente al primer clasificado utilizando un fondo y un color de texto diferentes.

## 6. Formateo de textos

Utiliza `String.format()` para preparar los textos que se mostrarán en pantalla.

Aplica los siguientes formatos:

| Información | Formato | Ejemplo |
|---|---|---|
| Posición | `%02d` | `01` |
| Nombre | `%-15s` | `Shadow` |
| Puntuación | `%,d` | `125.000` |
| Precisión | `%.1f%%` | `98,8%` |
| Tiempo | `%02d:%02d` | `04:32` |

Para la puntuación y la precisión, configura un objeto `Locale` español.

Recuerda que el símbolo `%` debe escribirse como `%%` cuando quieras mostrarlo literalmente.

## 7. Distribución gráfica

Calcula las posiciones de los diferentes elementos para que las columnas queden alineadas.

Utiliza `MeasureText()` para calcular la anchura de los textos cuando necesites centrarlos.

Procura mantener una separación suficiente entre las columnas y las filas.

## 8. Pie de pantalla

Añade en la parte inferior de la ventana el texto:

`TOP 5 - TEMPORADA 2026`

Debe aparecer centrado horizontalmente y utilizar un tamaño de fuente menor que el título principal.

## 9. Ampliaciones opcionales

Una vez terminada la aplicación, puedes incorporar las siguientes mejoras:

1. **Más jugadores:** amplía la clasificación para mostrar diez jugadores.
2. **Más estadísticas:** añade componentes al registro para almacenar el nivel alcanzado o los enemigos derrotados.
3. **Información adicional:** muestra debajo del nombre del jugador su puntuación media por minuto.
4. **Distinción de posiciones:** utiliza colores diferentes para los tres primeros clasificados.
5. **Cambio de temporada:** muestra un número de temporada diferente.

## Requisitos

- Definir un registro `PlayerScore` fuera de `main`.
- Utilizar un array de registros `PlayerScore`.
- No utilizar arrays paralelos para almacenar los datos de los jugadores.
- Acceder a la información mediante los métodos de acceso generados por el registro.
- Utilizar un bucle para recorrer la clasificación.
- Utilizar `String.format()` para preparar los textos.
- Utilizar `Locale` para controlar la representación de los números.
- Utilizar Jaylib para toda la representación gráfica.
- Utilizar `MeasureText()` cuando sea necesario calcular la posición de los textos.
- Mantener el código dentro del programa principal, sin crear métodos propios.