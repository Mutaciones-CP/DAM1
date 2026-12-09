# Ejercicio 11: Vehículo, coche y moto

## Descripción

Se crea una jerarquía en la que coche y moto son tipos concretos de vehículo. Los datos comunes se mantienen en la clase general, mientras que cada subclase incorpora la información que la diferencia. De este modo se evita repetir los atributos y se practica cómo reutilizar el constructor y los métodos de la clase padre desde las clases hijas.

El ejercicio también permite comprobar el uso de atributos `protected` y de `super` para ampliar la información mostrada por el vehículo. Por último, se introduce la palabra `final` aplicada a un método: se intenta redefinirlo desde una subclase para observar que Java lo impide, ya que ese método queda reservado para la implementación de la clase base.
