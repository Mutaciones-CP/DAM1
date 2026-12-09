public class TestCuentaBancaria {

    public static void main(String[] args) {
        CuentaBancaria cuentaMaria = new CuentaBancaria("María", 123.34);

        System.out.println(cuentaMaria);

        cuentaMaria.ingresar(20.34);

        cuentaMaria.retirar(10.43);

        System.out.println(cuentaMaria);

        try{
            cuentaMaria.ingresar(-1);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            cuentaMaria.retirar(-3);
        }catch ( IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            cuentaMaria.retirar(300);
        }catch ( IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            cuentaMaria.setTitular("");
        }catch( IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        System.out.println(cuentaMaria);
    }

}


