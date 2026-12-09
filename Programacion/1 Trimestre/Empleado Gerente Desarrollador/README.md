# Ejercicio 12: Empleado, gerente y desarrollador

## Descripción

Se modelan distintos puestos de trabajo a partir de una clase común llamada `Empleado`. Gerente y desarrollador heredan los datos básicos del empleado y añaden la información específica de su función. Así se practica cómo organizar clases relacionadas, aprovechar la inicialización de la superclase y ampliar el comportamiento sin duplicar la parte común.

La particularidad de este ejercicio es que los atributos de la clase padre son privados. Por ello, las subclases no acceden directamente a ellos, sino que utilizan los métodos públicos de consulta. La prueba permite reflexionar sobre qué cambiaría si esos atributos fueran `protected` y sobre las diferencias de acceso que ofrece cada modificador.
