# Práctica: Array Viewer – Visualizando arrays

## Objetivo

Desarrollar una aplicación gráfica utilizando Jaylib que permita visualizar el contenido de un array de números enteros.

En esta práctica trabajaremos con arrays, recorridos mediante bucles, acceso a sus elementos mediante índices y representación gráfica de estructuras de datos.

## Descripción

La aplicación generará un array de 20 números enteros aleatorios comprendidos entre 1 y 99.

El contenido del array se representará gráficamente mediante una fila de casillas rectangulares distribuidas horizontalmente y centradas en la ventana.

Cada casilla mostrará el valor almacenado en una posición del array. De esta manera, podremos observar cómo se organiza y representa gráficamente la información almacenada en un array.

## Representación gráfica

La aplicación deberá cumplir las siguientes características:

- La ventana tendrá una resolución de 1920 × 1080 píxeles.
- El fondo será de color negro.
- Se mostrarán 20 casillas distribuidas horizontalmente.
- Todas las casillas tendrán las mismas dimensiones.
- Las casillas estarán separadas por un espacio uniforme.
- La fila completa estará centrada horizontalmente en la ventana.
- Las casillas estarán centradas verticalmente.
- Cada casilla tendrá un contorno de color blanco.
- El número almacenado en cada posición aparecerá centrado dentro de su correspondiente casilla.

## Requisitos de implementación

1. Declara un array de tipo `int` con capacidad para almacenar 20 elementos.
2. Utiliza la clase `Random` para generar los valores iniciales del array. Cada elemento contendrá un número aleatorio entre 1 y 99, ambos incluidos.
3. Recorre el array mediante un bucle para inicializar todos sus elementos.
4. Utiliza otro recorrido para representar gráficamente el contenido del array.
5. Accede a cada elemento mediante su índice.
6. Calcula la posición horizontal de cada casilla teniendo en cuenta su índice, su tamaño y la separación entre elementos.
7. Calcula automáticamente las dimensiones de las casillas para que el array completo ocupe el espacio disponible, respetando los márgenes establecidos.
8. Calcula el tamaño y la posición del texto para que cada número aparezca centrado en su casilla.

## Consideraciones

- El tamaño del array debe estar definido mediante una constante.
- No se deben dibujar las casillas individualmente mediante instrucciones independientes. La representación debe realizarse recorriendo el array.
- Las dimensiones y posiciones de los elementos gráficos deben calcularse mediante expresiones, evitando utilizar coordenadas fijas para cada casilla.
- La aplicación permanecerá abierta hasta que el usuario solicite cerrarla.

## Resultado esperado

Al ejecutar la aplicación, aparecerá una fila de 20 casillas con números aleatorios, cada uno situado en su correspondiente posición.

La representación gráfica permitirá identificar visualmente la estructura del array: una colección de elementos del mismo tipo, almacenados en posiciones consecutivas e identificados mediante índices.