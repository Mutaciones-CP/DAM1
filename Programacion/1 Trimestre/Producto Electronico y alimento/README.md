# Ejercicio 14: Producto, electrónico y alimento

## Descripción

Se crea una clase general para representar productos y se especializa en dos categorías con características propias: los productos electrónicos y los alimentos. La información compartida y el cálculo del valor total se mantienen en la clase base, mientras que cada tipo concreto añade el dato que necesita para describir su naturaleza.

Con esta estructura se practica la herencia y la reutilización de funcionalidades comunes. También se refuerza la validación para evitar precios, cantidades o garantías negativas y se introduce `LocalDate` para trabajar con fechas de caducidad. La clase de prueba crea ejemplos de ambas categorías y comprueba que los datos que incumplen las reglas sean rechazados.
