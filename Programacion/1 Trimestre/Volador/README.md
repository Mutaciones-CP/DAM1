# Ejercicio 18: Volador

## Descripción

Este ejercicio utiliza una interfaz para describir el comportamiento que comparten distintos tipos de objetos capaces de volar. La interfaz declara una operación que cada clase implementa a su manera y proporciona comportamientos comunes para acciones como despegar y aterrizar. Así se estudia cómo una interfaz puede definir tanto lo que una clase debe hacer como parte de la implementación compartida.

Se practican varios elementos de las interfaces modernas de Java: constantes, métodos abstractos, métodos `default`, métodos estáticos y un método privado que sirve como apoyo interno. Ave y avión ofrecen respuestas distintas cuando corresponde, y la prueba recorre ambos mediante referencias del tipo `Volador` para comprobar el funcionamiento conjunto.
