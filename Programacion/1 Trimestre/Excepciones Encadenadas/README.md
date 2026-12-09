# Ejercicio 25: Excepciones encadenadas

## Descripción

Se implementa la lectura y validación de un puerto a partir de un texto. El método debe distinguir entre un dato que no se puede convertir a número y un número que está fuera del rango permitido. En ambos casos se comunica el problema mediante una excepción propia, pero se conserva información diferente según el origen del error.

La parte central consiste en encadenar excepciones: cuando falla la conversión, la excepción original se guarda como causa de la nueva excepción. Así no se pierde el detalle técnico que explica qué provocó el problema inicial. La prueba muestra el mensaje y consulta la causa con `getCause()`, comparando ese caso con el de un puerto numérico que simplemente está fuera de rango.
