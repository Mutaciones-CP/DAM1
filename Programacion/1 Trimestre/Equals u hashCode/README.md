# Ejercicio 8: equals y hashCode

## Descripción

En este ejercicio se define cuándo dos libros deben considerarse iguales atendiendo a la información que contienen, en lugar de fijarse únicamente en si son el mismo objeto en memoria. Para ello se personaliza la comparación entre objetos y se prepara una representación textual que facilite ver sus datos. La práctica ayuda a distinguir entre comparar referencias y comparar el contenido de dos instancias.

También se estudia la relación entre `equals()` y `hashCode()`. Ambos deben ser coherentes para que las clases funcionen correctamente en colecciones que utilizan códigos hash, como conjuntos y mapas. La clase de prueba contempla objetos con los mismos datos, comparaciones con `null`, con otro tipo de objeto y consigo mismo, para observar los distintos resultados.
