# Ejercicio 22: Tratamiento de excepciones y try-with-resources

## Descripción

Este programa reúne varios escenarios habituales en los que una entrada del usuario puede provocar errores. Se practica la conversión de texto a número y la respuesta del programa cuando el formato no es correcto. El flujo de lectura se repite hasta recibir un dato válido y se utiliza `finally` para ejecutar una acción tanto si la conversión funciona como si se produce una excepción.

También se trabaja con errores diferentes en una misma operación, como introducir un valor que no puede convertirse o utilizar un índice que no existe en un array. Por último, se analiza el orden de los bloques `catch`: las excepciones más específicas deben tratarse antes que las generales, porque un bloque general colocado primero impediría llegar a los posteriores.
