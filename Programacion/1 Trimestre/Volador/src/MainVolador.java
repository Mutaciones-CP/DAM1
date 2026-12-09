public class MainVolador {

    static void main(String[] args) {

        Volador[] listaVoladores = {
                new Ave(),
                new Avion()
        };

        System.out.println(Volador.ALTURA_MAXIMA_METROS);
        Volador.descripcion();

        for(Volador v : listaVoladores){

            v.despegar();
            v.aterrizar();
            v.volar();
            System.out.println();
        }
    }
}