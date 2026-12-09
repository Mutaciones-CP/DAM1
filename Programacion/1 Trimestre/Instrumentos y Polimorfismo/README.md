# Ejercicio 16: Instrumento y polimorfismo

## Descripción

Se representa una familia de instrumentos musicales que comparten una operación, pero la realizan de forma diferente según el tipo de instrumento. Al guardar objetos distintos en una colección de tipo `Instrumento`, se puede recorrer una única estructura y ejecutar el método correspondiente a cada objeto. Es una aplicación directa del polimorfismo y de la sobrescritura de métodos.

Además, se trabaja con `instanceof` y casting para acceder a una funcionalidad que solo existe en la batería. La práctica muestra por qué una referencia del tipo general no permite llamar directamente a métodos específicos de una subclase y qué sucede cuando se intenta convertir un objeto a una clase incompatible. También se introduce el uso de una lista de instrumentos y un método que recibe el tipo común.
