# Práctica: Reloj digital de siete segmentos

## Objetivo

Desarrollar un reloj digital utilizando Jaylib, representando las horas, los minutos y los segundos mediante dígitos construidos con segmentos rectangulares.

En esta práctica combinaremos los contenidos de Java que hemos trabajado hasta ahora:

- La clase `LocalDateTime` para obtener la fecha y hora actuales.
- La clase `String` para construir y recorrer cadenas de texto.
- El método `String.format()` para dar formato a la hora.
- Las estructuras de selección `switch` para determinar qué segmentos deben encenderse.
- Las estructuras condicionales `if` para dibujar los segmentos correspondientes.
- Los bucles para recorrer los caracteres de la hora.

## 1. Representación de los dígitos

Cada dígito se representará mediante siete segmentos rectangulares, identificados con las letras `a`, `b`, `c`, `d`, `e`, `f` y `g`.

La disposición de los segmentos será la siguiente:

```text
     a
   -----
  |     |
 f|     |b
  |  g  |
   -----
  |     |
 e|     |c
  |     |
   -----
     d
```

Cada segmento podrá estar encendido o apagado. Para representar un número, tendrás que determinar cuáles de los siete segmentos deben dibujarse.

Por ejemplo:

- El número `0` enciende todos los segmentos excepto `g`.
- El número `1` enciende únicamente `b` y `c`.
- El número `8` enciende los siete segmentos.

## 2. Obtener y formatear la hora

Utiliza `LocalDateTime.now()` para obtener la hora actual.

Construye una cadena con el formato:

`HH:mm:ss`

Por ejemplo:

`09:35:07`

Utiliza `String.format()` para asegurarte de que las horas, los minutos y los segundos siempre ocupen dos posiciones.

## 3. Recorrer la cadena de la hora

Recorre la cadena de la hora utilizando un bucle y accede a cada carácter mediante `charAt()`.

Debes distinguir dos situaciones:

- Si el carácter es `:`, dibuja los dos puntos que separan las horas, los minutos y los segundos.
- Si es un dígito, conviértelo a su valor numérico mediante una operación aritmética con el carácter `'0'`.

Por ejemplo:

```java
char character = time.charAt(i);
int digit = character - '0';
```

## 4. Determinar los segmentos mediante switch

Para cada dígito, utiliza una estructura `switch` que determine qué segmentos deben encenderse.

Declara siete variables booleanas, una para cada segmento:

- `a`
- `b`
- `c`
- `d`
- `e`
- `f`
- `g`

En cada caso del `switch`, asigna `true` o `false` a las siete variables según corresponda al número.

No utilices arrays para almacenar la configuración de los dígitos.

## 5. Dibujar los dígitos

Utiliza `DrawRectangle()` para representar los segmentos encendidos.

Cada dígito tendrá unas dimensiones determinadas por constantes:

- Anchura del dígito.
- Altura del dígito.
- Grosor de los segmentos.

Utiliza las variables booleanas para decidir qué rectángulos deben dibujarse.

Todos los segmentos de un mismo dígito tendrán el mismo color.

## 6. Distribución de los dígitos

La ventana tendrá unas dimensiones de 1080 × 720 píxeles.

Distribuye los seis dígitos y los dos separadores para que la hora aparezca centrada horizontalmente.

Ten en cuenta que:

- Los seis dígitos deben tener las mismas dimensiones.
- Debe existir una separación uniforme entre elementos.
- Los dos puntos deben quedar centrados verticalmente respecto a los dígitos.

## 7. Actualización del reloj

El reloj debe actualizarse continuamente mientras la ventana permanezca abierta.

Obtén la hora actual en cada iteración del bucle principal y vuelve a dibujar su representación.

El resultado debe ser un reloj digital que muestre la hora real del sistema y cuyos dígitos estén construidos exclusivamente mediante segmentos rectangulares.

## Ampliaciones opcionales

1. Cambia el color de los segmentos para conseguir diferentes estilos de reloj.
2. Dibuja los segmentos apagados con un color más oscuro, de forma que siempre se vea la estructura completa de cada dígito.
3. Añade la fecha debajo del reloj utilizando `String.format()` y `DrawText()`.
4. Añade un efecto visual para destacar los dos puntos separadores.
5. Permite cambiar el tamaño de los dígitos modificando únicamente las constantes que definen sus dimensiones.