# Ejercicio 19: Comparable

## Descripción

Se prepara una clase que representa corredores y se establece un criterio para comparar sus resultados. Al implementar `Comparable`, los objetos pueden ordenarse con las herramientas habituales de Java sin tener que escribir desde cero un algoritmo de ordenación. En este caso, el tiempo registrado permite determinar qué corredor va antes según el criterio elegido.

La práctica no se limita a ordenar una única vez: se modifica el criterio de comparación para observar cómo cambia el resultado. Se prueban la ordenación por tiempo ascendente, por tiempo descendente y por nombre. De esta manera se comprende el papel de `compareTo()` y cómo influye en métodos como `Arrays.sort()`.
