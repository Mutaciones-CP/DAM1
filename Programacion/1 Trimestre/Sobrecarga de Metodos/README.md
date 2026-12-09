# Ejercicio 7: Sobrecarga de métodos

## Descripción

Se construye una impresora sencilla que ofrece distintas formas de realizar una misma acción. Cada versión del método recibe parámetros diferentes y adapta el resultado al tipo de información que se quiere mostrar. Con ello se practica la sobrecarga: utilizar un mismo nombre de método para operaciones relacionadas, dejando que Java seleccione la versión adecuada según los argumentos recibidos.

La prueba también sirve para entender una limitación importante del lenguaje: no se pueden definir dos métodos que tengan la misma lista de parámetros y se diferencien únicamente por el tipo que devuelven. Al intentar hacerlo se observa el error de compilación y se explica por qué la selección de una sobrecarga depende de sus parámetros, no del valor de retorno.
