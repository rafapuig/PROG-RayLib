# Práctica: Dice Roll – Nuestro primer dado virtual

## Objetivo

Desarrollar una pequeña aplicación gráfica interactiva utilizando Jaylib que simule el lanzamiento de un dado de seis caras.

En esta práctica trabajaremos con la generación de números aleatorios mediante la clase `Random` y reforzaremos el uso de estructuras de control, variables, expresiones y representación de figuras geométricas.

## Descripción

La aplicación mostrará un dado de seis caras centrado en la ventana. El dado tendrá un fondo blanco, un contorno negro y los puntos correspondientes a su cara.

Al iniciar la aplicación, se mostrará una cara elegida aleatoriamente.

Cada vez que el usuario pulse el botón izquierdo del ratón, se realizará un nuevo lanzamiento y se actualizará la representación gráfica del dado.

Además, el resultado del lanzamiento se mostrará en la consola.

**Condición:** un nuevo lanzamiento no podrá mostrar la misma cara que el lanzamiento anterior. Es decir, si el dado muestra un 4, el siguiente lanzamiento deberá mostrar cualquiera de las otras cinco caras.

## Representación gráfica

El dado deberá cumplir las siguientes características:

- La ventana tendrá una resolución de 1920 × 1080 píxeles.
- El dado estará centrado horizontal y verticalmente.
- Su tamaño será equivalente a la mitad de la altura de la ventana.
- El fondo de la ventana será de color azul cielo.
- El dado tendrá fondo blanco, esquinas redondeadas y un contorno negro.
- Los puntos serán circulares, de color negro y con un tamaño proporcional al del dado.

La disposición de los puntos deberá corresponder con las seis caras tradicionales de un dado:

- **1:** un punto central.
- **2:** dos puntos en diagonal.
- **3:** dos puntos en diagonal y uno central.
- **4:** cuatro puntos en las esquinas.
- **5:** cuatro puntos en las esquinas y uno central.
- **6:** dos columnas de tres puntos.

## Requisitos de implementación

1. Utiliza la clase `Random` para generar los resultados de los lanzamientos.
2. El primer resultado se elegirá aleatoriamente al iniciar la aplicación.
3. Los lanzamientos posteriores se realizarán al pulsar el botón izquierdo del ratón.
4. No se permitirá repetir consecutivamente el mismo resultado.
5. La representación de los puntos deberá adaptarse automáticamente a la cara obtenida.
6. La posición y el tamaño de los elementos gráficos deberán calcularse a partir de las dimensiones y propiedades del dado, evitando utilizar coordenadas independientes para cada punto.
7. El resultado de cada nuevo lanzamiento se mostrará también en la consola.

## Consideraciones

- No es necesario implementar animaciones para simular el movimiento del dado.
- La aplicación deberá permanecer abierta hasta que el usuario solicite cerrarla.
- Se recomienda utilizar constantes para representar las dimensiones, alineaciones y proporciones de los elementos gráficos.

## Resultado esperado

Al ejecutar la aplicación, aparecerá un dado centrado en la ventana mostrando una de sus seis caras.

Cada clic del ratón provocará un nuevo lanzamiento, actualizando los puntos del dado y mostrando el resultado en la consola.