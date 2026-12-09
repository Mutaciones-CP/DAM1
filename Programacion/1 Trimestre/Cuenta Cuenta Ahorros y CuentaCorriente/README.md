# Ejercicio 15: Cuenta, cuenta de ahorros y cuenta corriente

## Descripción

Este ejercicio amplía el modelo de una cuenta bancaria mediante dos tipos de cuenta con reglas diferentes. La clase general concentra las operaciones comunes y sus validaciones, mientras que las cuentas especializadas modifican el comportamiento según sus características: una puede incrementar el saldo aplicando intereses y la otra permite disponer de una cantidad limitada por debajo de cero.

La práctica permite comprobar cómo la herencia facilita reutilizar las operaciones comunes y sobrescribir un método cuando una subclase necesita un comportamiento distinto. Los casos de prueba muestran tanto operaciones permitidas como operaciones que deben rechazarse, prestando especial atención al límite del descubierto y al cálculo de los intereses.
