# Práctica: Visualizador de algoritmos de ordenación

## Objetivo

Desarrollar una aplicación gráfica con Jaylib que permita visualizar paso a paso el funcionamiento de diferentes algoritmos de ordenación.

La aplicación representará los elementos de un array mediante barras verticales cuya altura dependerá del valor de cada elemento.

El usuario podrá seleccionar el algoritmo de ordenación, iniciar o pausar su ejecución, modificar la velocidad y generar nuevos conjuntos de datos aleatorios.

Además, se mostrarán diferentes estadísticas para observar el comportamiento de cada algoritmo durante la ordenación.

## 1. Configuración de la ventana

Crea una aplicación gráfica con Jaylib que abra una ventana de 1100 × 700 píxeles.

Establece una frecuencia de actualización de 60 FPS.

Utiliza un fondo claro y distribuye los diferentes elementos de la interfaz para que puedan visualizarse cómodamente:

- Nombre del algoritmo seleccionado.
- Instrucciones de uso.
- Representación gráfica del array.
- Estadísticas de ejecución.
- Estado actual del algoritmo.
- Velocidad de ejecución.
- Leyenda de colores.

## 2. Generación del array

La aplicación trabajará inicialmente con un array de 50 números enteros.

Genera sus valores aleatoriamente, comprendidos entre 5 y 100.

Utiliza dos arrays:

- `numbers`: contiene los valores sobre los que trabaja el algoritmo.
- `original`: conserva una copia del array inicial para poder recuperar su estado original.

Además, utiliza un array booleano `fixed` para identificar las posiciones que ya han quedado definitivamente ordenadas.

## 3. Representación gráfica del array

Representa cada elemento del array mediante una barra vertical.

La altura de cada barra será proporcional al valor del elemento correspondiente.

Utiliza las siguientes características:

- Anchura de las barras: 18 píxeles.
- Separación entre barras: 2 píxeles.
- Posición horizontal inicial: 40 píxeles.
- Línea base: 550 píxeles.

Dibuja también el índice de algunos elementos debajo de las barras, mostrando únicamente los índices múltiplos de cinco.

### Código de colores

Utiliza diferentes colores para identificar visualmente el estado de los elementos:

| Color | Significado |
|---|---|
| Gris claro | Elemento sin ordenar |
| Amarillo | Elemento que se está comparando |
| Rojo | Elemento que se está intercambiando o desplazando |
| Verde | Posición definitivamente ordenada |
| Azul claro | Zona ordenada de Insertion Sort |

Los colores de los elementos destacados deberán tener prioridad sobre el color que les correspondería por su estado general.

## 4. Algoritmos de ordenación

La aplicación permitirá seleccionar tres algoritmos diferentes:

### 4.1. Bubble Sort

Implementa el algoritmo de ordenación por el método de la burbuja.

En cada operación:

1. Compara dos elementos consecutivos.
2. Si están en orden incorrecto, intercambia sus posiciones.
3. Avanza a la siguiente pareja.
4. Cuando termina una pasada, considera definitiva la última posición de la zona pendiente de ordenar.
5. Repite el proceso hasta completar la ordenación.

Destaca los dos elementos que se están comparando.

Cuando se produzca un intercambio, utiliza el color rojo para identificarlos.

### 4.2. Selection Sort

Implementa el algoritmo de ordenación por selección.

En cada pasada:

1. Considera que el primer elemento de la zona pendiente es el mínimo provisional.
2. Recorre el resto de la zona pendiente buscando un valor menor.
3. Actualiza la posición del mínimo cuando encuentra un elemento inferior.
4. Al terminar el recorrido, intercambia el mínimo encontrado con el primer elemento de la zona pendiente.
5. Considera definitiva la posición que acaba de ordenar.

Durante la búsqueda, destaca el elemento que se está examinando y el mínimo provisional.

Cuando se produzca el intercambio, utiliza el color rojo.

### 4.3. Insertion Sort

Implementa el algoritmo de ordenación por inserción.

En cada iteración:

1. Selecciona el siguiente elemento de la zona pendiente de ordenar.
2. Guarda su valor en una variable denominada `keyValue`.
3. Compara ese valor con los elementos de la zona ordenada, comenzando por el último.
4. Mientras encuentre elementos mayores, los desplaza una posición hacia la derecha.
5. Inserta el valor seleccionado en su posición correspondiente.
6. Amplía la zona ordenada.

Representa la zona ordenada mediante barras de color azul claro.

Destaca el elemento que se está desplazando y muestra el valor de `keyValue` durante el proceso.

## 5. Ejecución paso a paso

Los algoritmos no deben ejecutarse completamente en una única iteración del bucle principal.

Cada operación deberá realizarse de forma independiente, dejando un intervalo de tiempo entre operaciones para que el usuario pueda observar el funcionamiento del algoritmo.

Utiliza:

- `GetFrameTime()` para obtener el tiempo transcurrido entre fotogramas.
- Una variable acumuladora para controlar el tiempo.
- Una variable `delay` para establecer el intervalo entre operaciones.

De esta manera, la aplicación podrá seguir dibujando la ventana mientras el algoritmo se encuentra en ejecución.

## 6. Controles de la aplicación

Implementa los siguientes controles mediante el teclado:

| Tecla | Acción |
|---|---|
| `1` | Seleccionar Bubble Sort |
| `2` | Seleccionar Selection Sort |
| `3` | Seleccionar Insertion Sort |
| `ESPACIO` | Iniciar o pausar la ejecución |
| `R` | Generar un nuevo array aleatorio |
| `+` | Aumentar la velocidad de ejecución |
| `-` | Reducir la velocidad de ejecución |

Al seleccionar otro algoritmo, la aplicación deberá recuperar el array original y reiniciar todos los datos relacionados con la ejecución.

Cuando se genere un nuevo array, también deberán reiniciarse los algoritmos y sus estadísticas.

Si se pulsa ESPACIO después de finalizar una ordenación, se deberá reiniciar el algoritmo antes de comenzar una nueva ejecución.

Establece un límite mínimo y máximo para el intervalo entre operaciones:

- Intervalo mínimo: 0,02 segundos.
- Intervalo máximo: 1 segundo.

## 7. Estadísticas de ejecución

Muestra en pantalla tres contadores que se actualizarán durante la ejecución:

### Comparaciones

Número de comparaciones realizadas entre elementos del array.

### Intercambios

Número de intercambios realizados entre dos posiciones del array.

### Desplazamientos

Número de movimientos realizados al desplazar elementos para dejar espacio a otro valor.

Ten en cuenta que cada algoritmo utiliza estas operaciones de manera diferente:

- Bubble Sort contabiliza comparaciones e intercambios.
- Selection Sort contabiliza comparaciones e intercambios.
- Insertion Sort contabiliza comparaciones y desplazamientos.

Reinicia los contadores cada vez que se inicie una nueva ejecución.

## 8. Estado de ejecución

Muestra el estado actual del algoritmo mediante un texto:

- `PAUSADO`: el algoritmo no está ejecutándose.
- `EJECUTANDO`: el algoritmo está realizando operaciones.
- `FINALIZADO`: todos los elementos están ordenados.

Muestra también el intervalo actual entre operaciones, expresado en segundos y con dos decimales.

## 9. Ampliaciones opcionales

Una vez terminada la aplicación, puedes incorporar algunas mejoras:

1. **Tamaño del array:** permite modificar el número de elementos que se van a ordenar.
2. **Comparación de algoritmos:** permite observar las estadísticas obtenidas por los tres algoritmos utilizando el mismo array inicial.
3. **Orden inverso:** incorpora una opción para ordenar los elementos de mayor a menor.
4. **Barras destacadas:** utiliza colores adicionales para identificar el mínimo y el máximo del array.
5. **Información adicional:** muestra el número de operaciones realizadas y el tiempo total de ejecución.
6. **Animación de intercambios:** incorpora una animación visual durante los intercambios y desplazamientos.

## Requisitos

- Utilizar Jaylib para toda la representación gráfica.
- Utilizar arrays para almacenar los datos.
- Utilizar bucles para recorrer y modificar los arrays.
- Implementar los tres algoritmos de ordenación sin utilizar métodos de ordenación de bibliotecas.
- Utilizar estructuras condicionales para controlar las operaciones de cada algoritmo.
- Permitir la ejecución paso a paso mediante un control temporal.
- Utilizar el teclado para controlar la aplicación.
- Mostrar estadísticas durante la ejecución.
- Mantener la aplicación gráfica operativa mientras se ejecutan los algoritmos.
- Mantener el código dentro del programa principal, sin crear métodos propios.