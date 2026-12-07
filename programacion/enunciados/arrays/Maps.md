# Map Viewer – Representando mapas con matrices

## Objetivo

Aprender a utilizar arrays bidimensionales para representar información estructurada y visualizarla mediante una aplicación gráfica con Jaylib.

## Descripción

En esta práctica vamos a representar un mapa mediante una matriz de números enteros. Cada posición de la matriz representa una casilla del mapa y su valor determina qué elemento debe dibujarse en ella.

El mapa estará formado por seis filas y siete columnas. Cada casilla podrá representar uno de los siguientes elementos:

| Valor | Constante | Elemento | Color |
|---:|---|---|---|
| 0 | `FREE` | Suelo transitable | Blanco |
| 1 | `WALL` | Pared u obstáculo | Marrón oscuro |
| 2 | `START` | Posición inicial | Verde |
| 3 | `FINISH` | Destino | Rojo |

La matriz que representa el mapa será:

```java
final int[][] map = {
    {2, 0, 0, 1, 0, 0, 0},
    {1, 1, 0, 1, 0, 1, 0},
    {0, 0, 0, 0, 0, 1, 0},
    {0, 1, 1, 1, 0, 0, 0},
    {0, 0, 0, 1, 1, 1, 0},
    {1, 1, 0, 0, 0, 0, 3}
};
```

## Representación gráfica

La aplicación abrirá una ventana cuyo tamaño dependerá de las dimensiones de la matriz y del tamaño elegido para cada casilla.

Cada elemento de la matriz se representará mediante un cuadrado:

- El fondo de la ventana será azul oscuro.
- Las casillas transitables serán blancas.
- Las paredes serán de color marrón oscuro.
- La casilla inicial será verde.
- La casilla de destino será roja.
- Todas las casillas tendrán un borde azul claro.

El resultado será un pequeño mapa formado por casillas cuadradas, similar a los escenarios de un videojuego 2D.

## Requisitos

1. Declarar las constantes necesarias para identificar los distintos tipos de casillas.
2. Crear una matriz bidimensional de enteros que represente el mapa.
3. Obtener el número de filas y columnas a partir de las dimensiones de la matriz.
4. Crear una ventana cuyo tamaño se adapte a las dimensiones del mapa.
5. Recorrer la matriz utilizando dos bucles anidados:
   - El bucle exterior recorrerá las filas.
   - El bucle interior recorrerá las columnas.
6. Obtener el valor de cada casilla mediante sus índices.
7. Determinar el color correspondiente a cada tipo de casilla.
8. Calcular la posición y las dimensiones del rectángulo que representa cada casilla.
9. Dibujar todas las casillas del mapa.

## Restricciones

- El mapa debe estar representado mediante una matriz bidimensional.
- No se deben dibujar las casillas individualmente mediante llamadas independientes.
- La representación gráfica debe generarse recorriendo la matriz con bucles.
- Las dimensiones de la ventana deben calcularse a partir del número de filas, columnas y tamaño de las casillas.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana mostrando el mapa completo, con sus paredes, zonas transitables, posición inicial y destino.

La aplicación permanecerá abierta hasta que el usuario la cierre.

## Ampliaciones opcionales

1. Modificar la matriz para diseñar mapas diferentes.
2. Cambiar el tamaño de las casillas y comprobar cómo afecta a las dimensiones de la ventana.
3. Añadir nuevos tipos de casillas, como agua, hierba o lava.
4. Crear un segundo mapa y permitir alternar entre ambos modificando la matriz utilizada.