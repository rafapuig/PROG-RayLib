# Texture Viewer – Carga de texturas desde los recursos

## Objetivo

Aprender a cargar imágenes almacenadas como recursos de la aplicación, utilizando la clase `Loader` de JavaCPP y la clase `File` de Java.

## Descripción

En la práctica anterior cargamos una textura indicando la ruta relativa de un archivo situado en la carpeta `assets` del proyecto.

En esta ocasión vamos a utilizar otro procedimiento: cargar una imagen que se encuentra entre los recursos incluidos en el módulo de la aplicación.

Para ello utilizaremos el método `extractResource()` de la clase `Loader`, que permite extraer un recurso y obtener un objeto `File` que representa el archivo extraído.

A partir de ese objeto podremos obtener su ruta absoluta mediante `getAbsolutePath()` y utilizarla para cargar la textura con `LoadTexture()`.

El archivo que vamos a utilizar será `objects.png`.

## Requisitos

1. Incorporar el archivo `objects.png` a los recursos del módulo.
2. Crear una ventana de 1920 × 1080 píxeles.
3. Obtener un objeto `File` a partir del recurso `objects.png`, utilizando `Loader.extractResource()`.
4. Obtener la ruta absoluta del archivo mediante `getAbsolutePath()`.
5. Cargar la imagen como una textura utilizando `LoadTexture()`.
6. Mostrar la textura en la esquina superior izquierda de la ventana.
7. Liberar la textura mediante `UnloadTexture()` antes de cerrar la ventana.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana con fondo gris claro en la que se mostrará la imagen `objects.png`.

La imagen deberá cargarse correctamente desde los recursos de la aplicación, sin necesidad de indicar una ruta relativa a la carpeta `assets`.

## Ampliaciones opcionales

1. Añadir otros archivos de imagen a los recursos del módulo y probar a cargarlos.
2. Utilizar diferentes nombres de recursos para comprobar cómo se localizan los archivos.
3. Comparar este procedimiento con el utilizado en la práctica anterior.