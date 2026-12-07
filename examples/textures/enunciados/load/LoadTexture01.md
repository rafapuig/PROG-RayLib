# Texture Viewer – Primera carga de texturas

## Objetivo

Familiarizarse con la carga y utilización de recursos gráficos externos en una aplicación Jaylib, aprendiendo a organizar los archivos del proyecto y a trabajar con objetos de tipo `Texture`.

## Descripción

En esta práctica vamos a crear nuestra primera aplicación capaz de cargar y mostrar una imagen externa como textura.

Hasta ahora hemos trabajado principalmente con elementos gráficos generados mediante instrucciones de dibujo de Jaylib. Sin embargo, en los videojuegos también necesitamos utilizar imágenes creadas previamente: personajes, escenarios, objetos, iconos, etc.

Para organizar estos recursos, crearemos una carpeta llamada `assets` en el proyecto. Dentro de ella crearemos otra carpeta llamada `textures`, donde almacenaremos las imágenes que utilizaremos como texturas.

La imagen que vamos a utilizar será:

`assets/textures/character.png`

Para cargarla utilizaremos el método `LoadTexture()` de Jaylib, que recibe la ruta del archivo y devuelve un objeto de tipo `Texture`.

Una vez cargada, podremos utilizar ese objeto para dibujar la imagen en la ventana mediante `DrawTexture()`.

Es importante recordar que las texturas se cargan en la memoria gráfica (GPU), por lo que debemos inicializar primero la ventana y el contexto gráfico antes de cargarlas. Cuando terminemos de utilizar una textura, también debemos liberar los recursos que ocupa mediante `UnloadTexture()`.

## Organización de los recursos

El proyecto deberá tener la siguiente estructura:

```text
Proyecto/
├── src/
│   └── ...
└── assets/
    └── textures/
        └── character.png
```

La ruta utilizada para cargar la imagen será relativa al directorio de trabajo desde el que se ejecuta la aplicación.

## Requisitos

1. Crear la carpeta `assets` en el proyecto.
2. Crear dentro de ella una carpeta `textures`.
3. Incorporar a esa carpeta la imagen `character.png`.
4. Crear una ventana de 1920 × 1080 píxeles.
5. Cargar la imagen mediante `LoadTexture()`, utilizando la ruta relativa `assets/textures/character.png`.
6. Guardar la textura obtenida en una variable de tipo `Texture`.
7. Mostrar la textura en la ventana mediante `DrawTexture()`, situándola en la esquina superior izquierda.
8. Mantener la ventana abierta hasta que el usuario la cierre.
9. Liberar la textura mediante `UnloadTexture()` antes de cerrar la ventana.

## Resultado esperado

Al ejecutar el programa aparecerá una ventana con fondo gris claro en la que se mostrará la imagen del personaje en su tamaño original, situada en la esquina superior izquierda.

## Ampliaciones opcionales

1. Añadir otras imágenes a la carpeta `textures` y probar a cargarlas.
2. Cambiar las coordenadas utilizadas en `DrawTexture()` para mostrar la imagen en diferentes posiciones.
3. Dibujar varias texturas simultáneamente.
4. Cambiar la organización de las carpetas y adaptar las rutas utilizadas para cargar las imágenes.
5. Probar qué sucede cuando se indica una ruta incorrecta o una imagen que no existe.


## Recursos
Las imagenes se encuentran en el siguiente enlace:
https://opengameart.org/content/zelda-like-tilesets-and-sprites