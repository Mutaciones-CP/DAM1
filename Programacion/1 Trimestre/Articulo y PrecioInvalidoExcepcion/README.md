# Ejercicio 24: Artículo y PrecioInvalidoException

## Descripción

Se crea una clase de artículo cuyo precio puede actualizarse siempre que el nuevo valor cumpla las reglas definidas. La validación se realiza dentro del propio método de actualización, de modo que cualquier parte del programa que intente cambiar el precio recibe la misma protección. El precio cero se considera válido, mientras que un valor negativo provoca una excepción específica.

El ejercicio introduce las excepciones no comprobadas mediante una clase propia que hereda de `RuntimeException`. La prueba permite comparar este tipo de excepción con la comprobada del ejercicio anterior y observar que el compilador no obliga a incluir un bloque `try-catch` ni a declarar la excepción con `throws`, aunque el programa pueda decidir capturarla.
