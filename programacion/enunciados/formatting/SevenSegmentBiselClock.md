# Práctica: Reloj digital de siete segmentos

## Objetivo

Desarrollar un reloj digital utilizando Jaylib que muestre la hora actual mediante una representación gráfica de siete segmentos, similar a la utilizada en los relojes digitales tradicionales.

En esta práctica trabajaremos especialmente con matrices, cadenas de caracteres, estructuras de control y representación gráfica mediante figuras geométricas.

## 1. Configuración de la ventana

Crea una aplicación gráfica con Jaylib que abra una ventana de 1080 × 720 píxeles.

Configura un fondo negro y establece una frecuencia de actualización de 60 FPS.

El reloj deberá aparecer centrado tanto horizontal como verticalmente.

## 2. Representación de los dígitos

Los relojes digitales tradicionales utilizan siete segmentos para representar los números del 0 al 9.

Cada segmento puede estar encendido o apagado. Para representar los diez dígitos, utiliza una matriz bidimensional de valores booleanos:

- Cada fila representa un dígito, del 0 al 9.
- Cada columna representa uno de sus siete segmentos.
- `true` indica que el segmento debe estar encendido.
- `false` indica que el segmento debe estar apagado.

Utiliza el siguiente esquema para identificar los segmentos:

```text
       --- a ---
      |         |
      f         b
      |         |
       --- g ---
      |         |
      e         c
      |         |
       --- d ---
```

Define una matriz que contenga la configuración de los siete segmentos para cada uno de los diez dígitos.

## 3. Construcción gráfica de los segmentos

Cada dígito tendrá las siguientes dimensiones:

- Anchura: 100 píxeles.
- Altura: 180 píxeles.
- Grosor de los segmentos: 16 píxeles.

**Los siete segmentos deberán tener ambos extremos biselados y puntiagudos**, no solamente uno de ellos. Por tanto:

- Los segmentos horizontales tendrán una punta triangular en el extremo izquierdo y otra en el derecho.
- Los segmentos verticales tendrán una punta triangular en el extremo superior y otra en el inferior.
- Cada segmento tendrá una silueta hexagonal simétrica, formada por dos puntas y un cuerpo central rectangular.
- Los biseles deberán ser visibles en ambos extremos, sin que otros segmentos los tapen ni se solapen con ellos.

Para construirlos puedes combinar rectángulos y triángulos mediante las funciones gráficas de Jaylib.

Dibuja los siete segmentos de cada dígito utilizando dos colores:

- Verde luminoso para los segmentos encendidos.
- Verde oscuro para los segmentos apagados.

De esta forma se visualizarán permanentemente los siete segmentos, aunque algunos no estén iluminados.

## 4. Representación de la hora

Obtén la hora actual utilizando `LocalDateTime.now()`.

Construye una cadena de caracteres con el formato:

`HH:mm:ss`

Por ejemplo:

`09:35:47`

Utiliza `String.format()` para obtener dos dígitos en cada componente de la hora.

Recorre la cadena de caracteres para determinar qué elemento debe dibujarse:

- Si el carácter es un dígito, dibuja el correspondiente número de siete segmentos.
- Si el carácter es `:`, dibuja dos pequeños círculos verdes como separador.

Para identificar el número correspondiente a un carácter numérico, puedes utilizar la expresión:

```java
int digit = character - '0';
```

## 5. Distribución de los elementos

Calcula la anchura total que ocupa el reloj teniendo en cuenta:

- Los seis dígitos.
- Los dos separadores.
- La separación entre los distintos elementos.

Utiliza ese valor para calcular la posición horizontal inicial y conseguir que el reloj quede centrado en la ventana.

Haz lo mismo con la posición vertical utilizando la altura de los dígitos.

Evita utilizar posiciones absolutas independientes para cada elemento: calcula las posiciones a partir de las dimensiones generales del reloj.

## 6. Actualización del reloj

El reloj debe actualizarse continuamente mientras la aplicación esté abierta.

Obtén la hora actual dentro del bucle principal de la aplicación para que los segundos vayan cambiando sin necesidad de reiniciar la ventana.

## 7. Ampliaciones opcionales

Una vez terminado el reloj básico, puedes incorporar algunas mejoras:

1. **Efecto de iluminación:** utiliza distintos tonos de verde para crear una apariencia más realista.
2. **Cambio de colores:** permite modificar el color de los segmentos encendidos.
3. **Formato de 12 horas:** muestra la hora en formato de 12 horas en lugar de 24.
4. **Fecha actual:** añade debajo del reloj la fecha del día.
5. **Animación:** crea un pequeño efecto visual cuando cambie el valor de los segundos.
6. **Redimensionamiento:** adapta el tamaño y la posición del reloj cuando cambien las dimensiones de la ventana.

## Requisitos

- Utilizar Jaylib para toda la representación gráfica.
- Utilizar una matriz bidimensional para almacenar los patrones de los diez dígitos.
- Utilizar bucles para recorrer los caracteres de la hora y los segmentos de cada dígito.
- Utilizar estructuras condicionales para distinguir los dígitos de los separadores.
- Construir los segmentos mediante figuras geométricas.
- No utilizar imágenes externas ni fuentes tipográficas para representar los números.
- Mantener el código dentro del programa principal, sin crear métodos propios.