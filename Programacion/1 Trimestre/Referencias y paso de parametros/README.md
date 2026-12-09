# Ejercicio 6: Referencias y paso de parámetros

## Descripción

Este ejercicio permite observar cómo se comportan las variables cuando se pasan a métodos en Java. Se comparan dos situaciones: modificar el contenido de un objeto recibido como parámetro y cambiar la referencia local para que apunte a otro objeto. Aunque ambas acciones se realizan dentro de un método, sus efectos sobre la variable original son distintos.

También se compara el comportamiento de los objetos con el de los tipos primitivos, y se estudia qué ocurre cuando dos variables apuntan al mismo objeto. Por último, se provoca el acceso a una referencia nula para reconocer la excepción que aparece. Los comentarios de la prueba ayudan a explicar por qué modificar un objeto puede apreciarse fuera del método, mientras que reasignar el parámetro no cambia la referencia original.
