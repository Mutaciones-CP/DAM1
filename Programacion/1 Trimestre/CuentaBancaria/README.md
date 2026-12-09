# Ejercicio 2: Cuenta bancaria

## Descripción

Se modela una cuenta bancaria cuyo saldo solo puede cambiar mediante operaciones propias de la cuenta. En lugar de permitir que cualquier parte del programa modifique el saldo directamente, se controla el acceso y se centralizan las reglas en los métodos de ingreso y retirada. De esta forma, la clase protege su estado y evita operaciones que no tendrían sentido en una cuenta real.

La prueba sirve para observar cómo responde la cuenta ante movimientos correctos y ante intentos inválidos, como retirar más dinero del disponible o ingresar una cantidad negativa. Al final se comprueba el saldo resultante y se utiliza la representación textual del objeto para mostrar sus datos.
