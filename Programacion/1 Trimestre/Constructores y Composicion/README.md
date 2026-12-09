# Ejercicio 10: Constructores y composición

## Descripción

Este ejercicio representa un ordenador compuesto por un procesador. La relación entre ambos es de composición: el procesador forma parte del ordenador, pero no es un tipo de ordenador ni se utiliza la herencia para modelarlo. Al crear un ordenador, también se prepara el objeto que representa su procesador y se muestra la información de ambos a través del ordenador.

Se practican varias alternativas de construcción de objetos y la reutilización de constructores mediante `this(...)`, estableciendo valores predeterminados cuando no se facilitan todos los datos. Además, se analiza qué ocurre cuando una clase declara un constructor propio y después se intenta crear una instancia sin argumentos: Java no añade automáticamente un constructor vacío en ese caso.
