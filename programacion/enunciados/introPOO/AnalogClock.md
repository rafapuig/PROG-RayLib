# Analog Clock – Nuestro primer reloj analógico

## Objetivo

Aprender a utilizar la clase `LocalDateTime` para obtener y consultar la fecha y hora actuales, aplicando sus valores para representar visualmente el paso del tiempo mediante un reloj analógico desarrollado con Jaylib.

## Descripción

En esta práctica vamos a desarrollar un reloj analógico que mostrará la hora actual del sistema mediante una representación gráfica.

Para obtener la fecha y hora actuales utilizaremos la clase `LocalDateTime`, perteneciente al paquete `java.time`.

A diferencia de `LocalDate`, que únicamente representa una fecha, `LocalDateTime` permite representar conjuntamente una fecha y una hora, incluyendo horas, minutos, segundos y fracciones de segundo.

Utilizaremos el método estático `LocalDateTime.now()` para obtener un objeto con la fecha y hora actuales. A partir de ese objeto consultaremos sus componentes mediante los métodos de instancia:

- `getHour()`: obtiene la hora.
- `getMinute()`: obtiene los minutos.
- `getSecond()`: obtiene los segundos.

Estos valores nos permitirán calcular el ángulo de cada una de las agujas del reloj y, a partir de él, determinar sus coordenadas para dibujarlas mediante Jaylib.

El reloj se actualizará continuamente, de manera que las agujas avanzarán conforme transcurra el tiempo.

## Representación gráfica

La aplicación mostrará un reloj analógico centrado en una ventana de 1080 × 1080 píxeles.

El reloj estará formado por los siguientes elementos:

- Una esfera circular.
- Doce marcas para representar las horas.
- Una aguja horaria.
- Una aguja minutera.
- Una aguja segundera.
- Un círculo central que servirá como unión de las agujas.

Cada aguja tendrá una longitud y un grosor diferentes para facilitar la lectura de la hora.

## Cálculo de las agujas

Para calcular la posición de las agujas tendremos que transformar las horas, minutos y segundos en ángulos.

Un reloj completo tiene 360 grados y está dividido en 12 horas, por lo que cada hora representa un desplazamiento de 30 grados.

De forma equivalente:

- Cada minuto representa un desplazamiento de 6 grados en la aguja minutera.
- Cada segundo representa un desplazamiento de 6 grados en la aguja segundera.

Además, las agujas horaria y minutera deben desplazarse progresivamente:

- La aguja horaria debe tener en cuenta los minutos transcurridos.
- La aguja minutera debe tener en cuenta los segundos transcurridos.

Para calcular las coordenadas de los extremos de las agujas utilizaremos las funciones trigonométricas de la clase `Math`, teniendo en cuenta que las coordenadas verticales de la ventana crecen hacia abajo.

## Requisitos

1. Crear una ventana de 1080 × 1080 píxeles.
2. Obtener la fecha y hora actuales mediante `LocalDateTime.now()`.
3. Consultar las horas, minutos y segundos mediante los métodos de instancia correspondientes.
4. Dibujar una esfera circular centrada en la ventana.
5. Representar las doce horas mediante marcas distribuidas uniformemente alrededor de la esfera.
6. Calcular el ángulo correspondiente a cada aguja.
7. Tener en cuenta los minutos al calcular la posición de la aguja horaria.
8. Tener en cuenta los segundos al calcular la posición de la aguja minutera.
9. Calcular las coordenadas de los extremos de las agujas mediante funciones trigonométricas.
10. Dibujar las tres agujas con diferentes longitudes, grosores y colores.
11. Actualizar la hora y la representación gráfica continuamente.
12. Mantener el reloj centrado en la ventana.

## Resultado esperado

Al ejecutar el programa aparecerá un reloj analógico que mostrará la hora actual del sistema.

Las agujas avanzarán continuamente y representarán correctamente las horas, los minutos y los segundos.

La representación deberá ser proporcional y mantener la distribución circular de las marcas horarias.

## Ampliaciones opcionales

1. Dibujar los números del 1 al 12 en lugar de utilizar únicamente marcas.
2. Añadir marcas pequeñas para representar los minutos.
3. Incorporar una esfera con un diseño personalizado.
4. Mostrar también la fecha actual utilizando los métodos de `LocalDateTime`.
5. Conseguir que la aguja segundera se desplace suavemente, teniendo en cuenta las fracciones de segundo.
6. Permitir modificar los colores de las agujas y de la esfera.
7. Añadir una representación digital de la hora debajo del reloj.