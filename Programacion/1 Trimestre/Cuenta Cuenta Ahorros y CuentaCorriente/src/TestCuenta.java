public class TestCuenta {
    static void main(String[] args) {
        Cuenta cuentas[] = {
            new CuentaAhorros(3456,1000,"Laringe", 3),
            new CuentaCorriente(2456, 1000, "Faringe", 500),
            new Cuenta(9786, 100, "Esfinge")
        };


        for(Cuenta c : cuentas){

            if(c instanceof CuentaAhorros){
                ((CuentaAhorros) c).aplicarInteres();
            }
        }


        cuentas[1].retirar(1200);

        try{
            cuentas[1].retirar(400);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try{
            cuentas[2].retirar(150);
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        for(Cuenta c : cuentas){
            c.mostrarInformacion();
            
        }
    }
}
