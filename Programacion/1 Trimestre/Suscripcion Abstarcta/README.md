# Ejercicio 17: Suscripción abstracta

## Descripción

Se define una idea general de suscripción que reúne los datos y el comportamiento compartido, pero deja pendiente el cálculo de la cuota mensual. Cada modalidad concreta resuelve ese cálculo a su manera: una utiliza una cantidad fija y otra depende del consumo realizado. La clase abstracta establece así una estructura común sin obligar a que todas las suscripciones calculen su precio del mismo modo.

La prueba utiliza referencias del tipo abstracto para trabajar con distintas modalidades de suscripción de forma uniforme. Se muestra la información de cada usuario, se calcula su cuota mediante el método redefinido en cada subclase y se obtiene el importe conjunto. También se comprueba que una clase abstracta no puede instanciarse directamente.
