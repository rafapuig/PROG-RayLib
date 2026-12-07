# Dice Roll – Representando datos mediante registros

## Objetivo

Revisar la práctica del dado virtual realizada anteriormente, introduciendo los **registros (`record`)** como una forma de agrupar datos relacionados y representar información estructurada.

## Descripción

En esta práctica vamos a recuperar la aplicación del dado virtual desarrollada anteriormente con Jaylib.

El funcionamiento seguirá siendo el mismo: al iniciar la aplicación se mostrará un dado con una cara aleatoria y, cada vez que el usuario pulse el botón izquierdo del ratón, se generará una nueva cara. No se permitirá obtener dos veces consecutivas el mismo resultado.

La principal novedad estará en la forma de representar las posiciones de los puntos que aparecen en cada cara del dado.

En lugar de utilizar coordenadas independientes, definiremos un registro llamado `Coordinate` que agrupará las dos componentes necesarias para identificar la posición de cada punto:

- `vertical`: posición vertical (`TOP`, `MIDDLE` o `BOTTOM`).
- `horizontal`: posición horizontal (`LEFT`, `CENTER` o `RIGHT`).

Por ejemplo, la posición superior izquierda se representará mediante:

```java
new Coordinate(TOP, LEFT)
```

Cada cara del dado estará formada por un conjunto de coordenadas. Las seis caras se almacenarán en una estructura de arrays bidimensionales.

## Representación gráfica

La aplicación mantendrá el aspecto de la práctica original:

- Ventana con resolución de 1920 × 1080 píxeles.
- Fondo azul claro.
- Dado cuadrado blanco con bordes negros y esquinas redondeadas.
- Puntos negros distribuidos según la cara obtenida.
- El dado aparecerá centrado en la ventana.

Cada cara deberá representar correctamente la distribución tradicional de los puntos de un dado.

## Requisitos

1. Definir las constantes necesarias para representar las posiciones verticales y horizontales.
2. Declarar el registro `Coordinate`, con dos componentes enteras: `vertical` y `horizontal`.
3. Crear las coordenadas necesarias para representar las distintas posiciones que pueden ocupar los puntos del dado.
4. Definir las seis caras del dado mediante arrays de coordenadas.
5. Agrupar las seis caras en un único array bidimensional llamado `diceFacesDots`.
6. Crear un objeto `Random` para generar los resultados aleatorios.
7. Seleccionar una cara aleatoria al iniciar la aplicación.
8. Permitir generar una nueva cara al pulsar el botón izquierdo del ratón, evitando repetir el resultado anterior.
9. Recorrer las coordenadas correspondientes a la cara actual para dibujar sus puntos.
10. Utilizar los métodos de acceso del registro para consultar las componentes `vertical` y `horizontal` de cada coordenada.

## Restricciones

- Las posiciones de los puntos deben representarse mediante objetos del registro `Coordinate`.
- No se deben utilizar arrays de dos enteros para almacenar las coordenadas.
- Las seis caras deben almacenarse conjuntamente en una única estructura.
- La representación gráfica debe realizarse mediante bucles, sin dibujar manualmente cada punto de cada cara.
- Se debe mantener el funcionamiento de la aplicación original.

## Resultado esperado

Al ejecutar el programa aparecerá el dado mostrando una de sus seis caras.

Cada vez que se pulse el botón izquierdo del ratón, el dado cambiará a una cara diferente de forma aleatoria, sin repetir inmediatamente la anterior.

El resultado será visualmente equivalente al de la práctica original, pero utilizando registros para representar de forma más clara y organizada las posiciones de los puntos.

## Ampliaciones opcionales

1. Añadir una pequeña etiqueta que muestre el número obtenido.
2. Modificar el tamaño del dado y comprobar que las posiciones de los puntos se adaptan correctamente.
3. Añadir un segundo dado y mostrar simultáneamente los resultados de ambos.