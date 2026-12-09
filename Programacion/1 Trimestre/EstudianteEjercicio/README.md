# Ejercicio 4: Estudiante

## Descripción

Se desarrolla una clase para representar estudiantes y controlar que sus datos académicos y personales estén dentro de unos límites válidos. El ejercicio permite practicar la validación de valores numéricos, especialmente los límites de una nota, y comprobar que la edad no pueda tomar valores negativos. La propia clase se encarga de mantener los objetos en un estado correcto.

La parte más importante es el contador compartido por todos los estudiantes. Se utiliza para conocer cuántos objetos se han creado correctamente, por lo que un intento fallido de construcción no debe alterar el total. La clase de prueba compara distintos valores de nota y permite comprobar que el contador refleja únicamente las creaciones válidas.
