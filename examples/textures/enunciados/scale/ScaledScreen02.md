# Virtual Resolution – Resolución virtual basada en una textura

## Objetivo

Aprender a utilizar las dimensiones de una textura para establecer automáticamente la resolución virtual de una aplicación gráfica, adaptando su representación al tamaño de una ventana redimensionable.

## Descripción

En la práctica anterior definimos manualmente las dimensiones de la resolución virtual. En esta ocasión vamos a conseguir el mismo resultado, pero utilizando las dimensiones de una imagen cargada como textura.

Para ello, cargaremos la imagen `Overworld.png` mediante `Loader.cacheResource()` y `LoadTexture()`. Una vez obtenida la textura, consultaremos sus dimensiones mediante los métodos de instancia `width()` y `height()`.

Utilizaremos esos valores para establecer las dimensiones de nuestra **resolución virtual** (*virtual resolution*) y crear la correspondiente textura de renderizado mediante `LoadRenderTexture()`.

De esta forma, el espacio lógico de representación tendrá exactamente las mismas dimensiones que la imagen original.

Al igual que en la práctica anterior, dibujaremos primero sobre la textura de renderizado y después trasladaremos su contenido a la ventana real.

Para adaptar la imagen al tamaño de la ventana utilizaremos **escalado uniforme** (*uniform scaling*), conservando su relación de aspecto (*aspect ratio*).

Cuando las proporciones de la ventana y de la resolución virtual no coincidan, aparecerán bandas negras para completar el espacio sobrante:

- **Letterboxing:** bandas negras en la parte superior e inferior.
- **Pillarboxing:** bandas negras en los laterales.

La imagen permanecerá centrada y no sufrirá deformaciones, independientemente de las dimensiones de la ventana.

## Requisitos

1. Crear una ventana de 1920 × 1080 píxeles que permita modificar sus dimensiones.
2. Cargar la imagen `Overworld.png` mediante `Loader.cacheResource()` y `LoadTexture()`.
3. Obtener las dimensiones de la textura utilizando los métodos `width()` y `height()`.
4. Utilizar las dimensiones obtenidas para definir la resolución virtual.
5. Crear una textura de renderizado mediante `LoadRenderTexture()`, utilizando las dimensiones de la resolución virtual.
6. Dibujar la imagen sobre la textura de renderizado utilizando `BeginTextureMode()` y `EndTextureMode()`.
7. Calcular el factor de escala uniforme necesario para adaptar la resolución virtual al tamaño actual de la ventana. Se utilizará el menor de los factores de escala horizontal y vertical para evitar que la imagen sobrepase los límites de la ventana.
8. Calcular las dimensiones de destino aplicando el factor de escala, manteniendo la relación de aspecto original.
9. Calcular la posición del área de destino para centrar la imagen escalada dentro de la ventana.
10. Mostrar el contenido de la textura de renderizado mediante `DrawTexturePro()`.
11. Utilizar un fondo negro para las zonas sobrantes, generando el efecto de letterboxing o pillarboxing cuando sea necesario.
12. Permitir alternar entre el modo ventana y pantalla completa pulsando F11.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana que mostrará la imagen `Overworld.png` utilizando una resolución virtual cuyas dimensiones coincidirán con las de la propia imagen.

Al modificar las dimensiones de la ventana, la imagen se adaptará automáticamente mediante escalado uniforme, manteniendo sus proporciones y permaneciendo centrada.

Cuando la relación de aspecto de la ventana no coincida con la de la imagen, aparecerán bandas negras mediante letterboxing o pillarboxing.

## Ampliaciones opcionales

1. Sustituir `Overworld.png` por otras imágenes de diferentes dimensiones y relaciones de aspecto.
2. Comprobar cómo cambia el comportamiento de la aplicación al utilizar imágenes panorámicas o imágenes con proporciones más cuadradas.
3. Comparar esta solución con la de la práctica anterior, en la que las dimensiones virtuales se definían manualmente.
4. Probar diferentes imágenes y observar cómo sus dimensiones determinan automáticamente el espacio lógico de representación.