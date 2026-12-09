# Ejercicio 21: Combinar extends e implements

## Descripción

Se combinan en una misma jerarquía una clase abstracta, la herencia y varias interfaces. Futbolistas y ciclistas comparten una identidad como deportistas, pero calculan su puntuación a partir de datos diferentes. Además, ambos pueden exportar su información, mientras que los futbolistas incorporan un criterio de comparación para poder ordenarse entre sí.

La práctica permite ver que una clase puede heredar de una única clase base e implementar varias interfaces al mismo tiempo. En la prueba se ordenan futbolistas y se recorre una colección de elementos exportables que mezcla distintos tipos de deportista. Así se utiliza el polimorfismo para tratar de manera común objetos que no tienen exactamente la misma clase.
