# Ejercicio 20: Interfaces que extienden interfaces

## Descripción

La primera parte muestra cómo una interfaz puede reunir las capacidades definidas por otras interfaces. Una canción implementa la interfaz más completa, pero puede utilizarse mediante referencias de distintos tipos, y cada referencia permite acceder únicamente a los métodos que declara su propio tipo. Esto ayuda a entender cómo se combinan contratos y cómo se limita la visibilidad de las operaciones disponibles.

La segunda parte aborda un conflicto entre métodos `default`: dos interfaces proporcionan una implementación con el mismo nombre y la clase que implementa ambas debe decidir cuál utilizar. Se resuelve redefiniendo el método y llamando expresamente a una de las implementaciones heredadas, para después añadir el comportamiento propio del teléfono.
