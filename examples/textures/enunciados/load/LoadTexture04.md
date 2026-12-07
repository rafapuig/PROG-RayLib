# Texture Viewer – Escalado de imágenes antes de cargar la textura

## Objetivo

Aprender a manipular imágenes en memoria antes de convertirlas en texturas, utilizando las clases `Image` y `Texture` de Jaylib.

## Descripción

En las prácticas anteriores hemos cargado imágenes directamente como texturas mediante `LoadTexture()`.

En esta ocasión vamos a utilizar un procedimiento diferente: primero cargaremos la imagen en la memoria principal (RAM), modificaremos sus dimensiones y posteriormente la convertiremos en una textura para poder dibujarla.

Para ello utilizaremos los siguientes métodos:

- `LoadImage()`: carga una imagen en memoria y devuelve un objeto `Image`.
- `ImageResizeNN()`: modifica las dimensiones de una imagen utilizando el algoritmo de vecino más próximo (*Nearest Neighbor*).
- `LoadTextureFromImage()`: crea una textura a partir de una imagen.
- `UnloadImage()`: libera la imagen de la memoria principal.
- `UnloadTexture()`: libera la textura de la memoria gráfica.

La imagen que utilizaremos será `NPC_test.png`, almacenada entre los recursos del módulo y obtenida mediante `Loader.cacheResource()`.

Aplicaremos un factor de escalado de 8, multiplicando por ese valor tanto la anchura como la altura originales de la imagen.

## Requisitos

1. Crear una ventana de 1920 × 1080 píxeles.
2. Obtener el archivo `NPC_test.png` mediante `Loader.cacheResource()`.
3. Cargar la imagen en memoria utilizando `LoadImage()`.
4. Obtener las dimensiones originales de la imagen.
5. Redimensionar la imagen multiplicando su anchura y altura por el factor de escalado.
6. Utilizar `ImageResizeNN()` para realizar el redimensionamiento.
7. Crear una textura a partir de la imagen modificada mediante `LoadTextureFromImage()`.
8. Liberar la imagen de la memoria principal mediante `UnloadImage()`, una vez creada la textura.
9. Mostrar la textura en la ventana mediante `DrawTexture()`.
10. Liberar la textura mediante `UnloadTexture()` antes de cerrar la ventana.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana con fondo gris claro en la que se mostrará el personaje `NPC_test.png` ampliado ocho veces respecto a sus dimensiones originales.

El escalado deberá conservar los píxeles originales de la imagen, sin introducir suavizado, por lo que resultará especialmente adecuado para gráficos de estilo pixel art.

## Ampliaciones opcionales

1. Probar diferentes factores de escalado.
2. Comparar el resultado de `ImageResizeNN()` con otros métodos de redimensionamiento disponibles en Jaylib.
3. Mostrar simultáneamente la imagen original y la imagen ampliada para comparar sus dimensiones y apariencia.
4. Modificar el factor de escalado y comprobar cómo afecta al tamaño final de la textura.