public class MainSuscripcion {

    static void main(String[] args) {
        /*java: Suscripcion is abstract; cannot be instantiated
        new Suscripcion("x");
         */

        double importeTotal = 0;

        try{
            new SuscripcionFija("Pepe", -12);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            new SuscripcionPorUso("Maria", -12,2);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            new SuscripcionPorUso("Alvaro", 12,-2);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        Suscripcion[] listaSuscripciones = {
                new SuscripcionFija("Fernando", 23.4),
                new SuscripcionPorUso("Anastasia", 15, 2)
        };

        for(Suscripcion l : listaSuscripciones){

            l.mostrarUsuario();
            System.out.println("Su cuota:" + l.calcularCuotaMensual());
            importeTotal += l.calcularCuotaMensual();
        }
        System.out.println("Importe total recaudado: "+ importeTotal);
    }
}