# Ejercicio 5: Profesor

## Descripción

En este ejercicio se crea una clase que agrupa la información de un profesor y ofrece métodos para consultar y modificar sus datos. Se refuerza la idea de que las reglas de validación deben estar en la clase que representa el objeto, no repartidas por el programa. Por eso se controla que los campos de texto tengan contenido y que el salario no sea negativo.

La prueba se centra en distinguir entre un valor inválido y uno que sí está permitido: un salario de cero es aceptable, aunque uno negativo debe rechazarse. También se practica la presentación de los datos del profesor, tanto mediante `toString()` como a través de un método específico de información.
