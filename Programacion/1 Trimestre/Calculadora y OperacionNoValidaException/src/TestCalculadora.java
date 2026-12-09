public class TestCalculadora{

    static void main(String[] args) {
        Calculadora operaciones[] = {
                new Calculadora(2, 2, "suma"),
                new Calculadora(2,6,"resta"),
                new Calculadora(3,3,"multiplicacion"),
                new Calculadora(14,7,"division"),
                new Calculadora(4,0,"division"),
                new Calculadora(4,5,"logaritmo")
        };

/*Hacemos que herede de Excepction porque queremos gestionar la excepcion mediante try-catch y throws
Porque estamos utilizando un metodo que hereda de Exception
Porque es una excepcion que hereda de RuntimeException
Throw lanza una excepcion y throws declara que un metodo puede propagar una excepcion
*/

            for(Calculadora c : operaciones){
                try{
                    System.out.println(c.getOperacion());
                    System.out.println(c.calcular());
                }catch(OperacionNoValidaException e){
                    System.out.println("Operacion no valida");
                }catch(ArithmeticException e){
                    System.out.println("Division entre 0 no valida");
                }
            }

    }
}
