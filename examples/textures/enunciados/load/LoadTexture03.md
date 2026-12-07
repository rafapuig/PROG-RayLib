# Texture Viewer – Carga de texturas mediante caché

## Objetivo

Aprender a utilizar la caché de recursos de JavaCPP para localizar archivos incluidos entre los recursos de la aplicación y cargarlos como texturas.

## Descripción

En las prácticas anteriores hemos utilizado dos procedimientos para cargar imágenes:

- Cargar una imagen desde un archivo situado en la carpeta `assets` del proyecto.
- Extraer un recurso de la aplicación mediante `Loader.extractResource()` y obtener un objeto `File`.

En esta ocasión utilizaremos otro método de la clase `Loader`: `cacheResource()`.

Este método permite obtener un objeto `File` asociado a un recurso almacenado en la caché de JavaCPP.

Una vez obtenido el archivo, el procedimiento para cargar y mostrar la textura será el mismo que en las prácticas anteriores.

El recurso que vamos a utilizar será `Overworld.png`.

## Requisitos

1. Incorporar el archivo `Overworld.png` a los recursos del módulo.
2. Crear una ventana de 1920 × 1080 píxeles.
3. Obtener un objeto `File` mediante `Loader.cacheResource()`.
4. Obtener la ruta absoluta del archivo mediante `getAbsolutePath()`.
5. Cargar la imagen como una textura utilizando `LoadTexture()`.
6. Mostrar la textura en la esquina superior izquierda de la ventana.
7. Liberar la textura mediante `UnloadTexture()` antes de cerrar la ventana.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana con fondo gris claro en la que se mostrará la imagen `Overworld.png`, obtenida mediante la caché de recursos de JavaCPP.

## Ampliaciones opcionales

1. Probar a cargar otros recursos mediante `cacheResource()`.
2. Comparar el código de esta práctica con el de la práctica anterior.
3. Cargar varias texturas utilizando este procedimiento.