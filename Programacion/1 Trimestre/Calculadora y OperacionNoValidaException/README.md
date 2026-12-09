# Ejercicio 23: Calculadora y OperacionNoValidaException

## Descripción

Se desarrolla una calculadora que recibe dos números y una operación expresada como texto. El programa reconoce las operaciones contempladas y realiza el cálculo correspondiente; cuando recibe una operación desconocida, comunica el problema mediante una excepción propia. De este modo se practica cómo crear una excepción comprobada para representar un error específico de la aplicación.

La prueba diferencia ese error de una división entre cero, que provoca una excepción propia de Java. A partir de ambos casos se estudia por qué unas excepciones deben capturarse o declararse y otras no, además de aclarar la función de `throw` y `throws` en la generación y declaración de excepciones.
