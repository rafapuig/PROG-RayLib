# Digital Clock – Nuestro primer reloj digital

## Objetivo

Aprender a utilizar los métodos `String.format()` y `String.formatted()` para construir cadenas de texto con un formato determinado, aplicando estos conocimientos al desarrollo de un reloj digital con Jaylib.

## Descripción

En esta práctica vamos a desarrollar un reloj digital que mostrará continuamente la hora y la fecha actuales del sistema.

Para obtener esta información utilizaremos la clase `LocalDateTime`, que ya conocemos de la práctica del reloj analógico.

La diferencia es que, en lugar de representar la hora mediante agujas y cálculos trigonométricos, construiremos cadenas de texto que posteriormente mostraremos en pantalla mediante Jaylib.

Utilizaremos `String.format()` para generar una representación de la hora con el formato `HH:mm:ss`. De esta manera, cada componente ocupará siempre dos posiciones, completando con ceros a la izquierda cuando sea necesario.

Por ejemplo:

- Las 9 horas se representarán como `09`.
- Los 5 minutos se representarán como `05`.
- Los 3 segundos se representarán como `03`.

También mostraremos la fecha actual con el formato `dd/MM/yyyy` y el día de la semana.

Para construir estas cadenas utilizaremos diferentes especificadores de formato, como `%d`, `%02d` y `%04d`.

La aplicación actualizará continuamente la hora y mostrará la información centrada en la ventana.

## Representación gráfica

La aplicación mostrará una ventana de 1080 × 720 píxeles con un diseño de reloj digital.

La información se distribuirá de la siguiente manera:

- **Hora:** mostrada en la zona central, con un tamaño de letra grande y formato `HH:mm:ss`.
- **Fecha:** situada debajo de la hora, con formato `dd/MM/yyyy`.
- **Día de la semana:** situado debajo de la fecha.

Se utilizará un fondo oscuro y textos de color claro para conseguir una apariencia similar a la de un reloj digital.

## Requisitos

1. Crear una ventana de 1080 × 720 píxeles.
2. Obtener continuamente la fecha y hora actuales mediante `LocalDateTime.now()`.
3. Construir una cadena con la hora actual utilizando `String.format()` y el formato `%02d:%02d:%02d`.
4. Construir otra cadena con la fecha actual utilizando el formato `%02d/%02d/%04d`.
5. Obtener el día de la semana mediante el método `getDayOfWeek()` y mostrarlo en pantalla.
6. Dibujar la hora con un tamaño de letra considerablemente mayor que el resto de la información.
7. Mostrar la fecha y el día de la semana debajo de la hora.
8. Centrar horizontalmente los textos en la ventana.
9. Actualizar la información continuamente para que el reloj muestre siempre la hora actual.

## Resultado esperado

Al ejecutar el programa aparecerá un reloj digital que mostrará la hora, la fecha y el día de la semana actuales.

Por ejemplo, su representación podría ser:

```text
              21:35:08

              07/12/2026

                 LUNES
```

La hora se actualizará continuamente, mientras que la fecha y el día de la semana cambiarán cuando corresponda.

## Ampliaciones opcionales

1. Utilizar `String.formatted()` como alternativa a `String.format()`.
2. Mostrar también la hora en formato de 12 horas, indicando si corresponde a la mañana o a la tarde.
3. Mostrar los nombres de los días de la semana en español. Para ello, se puede utilizar una estructura `switch` que transforme el valor obtenido mediante `getDayOfWeek()` en su correspondiente nombre.
4. Incorporar el nombre del mes en la representación de la fecha.
5. Añadir un mensaje de saludo que cambie según la hora del día.
6. Diseñar una apariencia similar a la de un reloj LED, utilizando colores y tamaños de texto diferentes.