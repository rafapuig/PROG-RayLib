# Virtual Resolution – Escalado mediante resolución virtual

## Objetivo

Aprender a utilizar una resolución virtual para independizar las dimensiones del espacio de dibujo de las dimensiones reales de la ventana, adaptando la representación gráfica cuando esta se redimensiona.

## Descripción

En esta práctica vamos a desarrollar una aplicación gráfica con una ventana redimensionable que utilizará una **resolución virtual** (*virtual resolution*) para representar su contenido.

En lugar de dibujar directamente sobre la ventana, crearemos una textura de renderizado mediante `LoadRenderTexture()`. Esta textura tendrá unas dimensiones virtuales definidas por nosotros, independientes del tamaño real de la ventana.

Para este ejercicio utilizaremos una resolución virtual de 320 × 240 píxeles, que mantiene una relación de aspecto de 4:3.

Cargaremos la imagen `Overworld.png` y la dibujaremos sobre la resolución virtual. Posteriormente, mostraremos el contenido de esa textura de renderizado en la ventana real, calculando el factor de escala necesario para aprovechar el máximo espacio posible sin deformar la imagen.

Para conseguirlo, utilizaremos un **escalado uniforme** (*uniform scaling*): aplicaremos el mismo factor de escala en los dos ejes, horizontal y vertical. De esta manera, se conservará la relación de aspecto (*aspect ratio*) de la resolución virtual.

Cuando la relación de aspecto de la ventana no coincida con la de la resolución virtual, quedarán zonas sin ocupar. Estas bandas se conocen como **letterboxing**, cuando aparecen en la parte superior e inferior, y **pillarboxing**, cuando aparecen en los laterales.

La aplicación utilizará un fondo negro para mostrar estas bandas, centrando la imagen escalada dentro de la ventana.

## Requisitos

1. Crear una ventana de 1920 × 1080 píxeles que permita modificar sus dimensiones.
2. Definir una resolución virtual independiente de las dimensiones de la ventana.
3. Crear una textura de renderizado mediante `LoadRenderTexture()`, utilizando las dimensiones virtuales.
4. Cargar la imagen `Overworld.png` mediante `Loader.cacheResource()`.
5. Dibujar la imagen sobre la textura de renderizado utilizando `BeginTextureMode()` y `EndTextureMode()`.
6. Calcular el factor de escala uniforme necesario para adaptar la resolución virtual al tamaño actual de la ventana. Se utilizará el menor de los factores de escala horizontal y vertical para evitar que la imagen sobrepase los límites de la ventana.
7. Calcular las dimensiones de destino aplicando el factor de escala, manteniendo la relación de aspecto original.
8. Calcular la posición del área de destino para centrar la imagen escalada dentro de la ventana.
9. Mostrar el contenido de la textura de renderizado mediante `DrawTexturePro()`.
10. Utilizar un fondo negro para las zonas sobrantes, generando el efecto de letterboxing o pillarboxing cuando sea necesario.
11. Permitir alternar entre el modo ventana y pantalla completa pulsando F11.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana que mostrará la imagen `Overworld.png` utilizando una resolución virtual de 320 × 240 píxeles.

Al modificar las dimensiones de la ventana, la imagen se adaptará automáticamente mediante escalado uniforme, manteniendo sus proporciones y permaneciendo centrada.

Cuando la relación de aspecto de la ventana no coincida con la de la resolución virtual, aparecerán bandas negras:

- **Letterboxing:** bandas negras en la parte superior e inferior.
- **Pillarboxing:** bandas negras en los laterales.

## Ampliaciones opcionales

1. Probar diferentes resoluciones virtuales y comparar los resultados.
2. Modificar la relación de aspecto de la resolución virtual y observar cuándo aparece letterboxing o pillarboxing.
3. Comprobar el comportamiento de la aplicación al cambiar repetidamente entre ventana y pantalla completa.
4. Sustituir la imagen por otra textura y observar cómo se adapta a la resolución virtual.
5. Experimentar con diferentes colores de fondo para las bandas sobrantes.