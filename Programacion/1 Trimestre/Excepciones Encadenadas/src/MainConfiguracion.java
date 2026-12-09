public class MainConfiguracion {

    static void main(String[] args) {

        /*
        Una excepción que conserva otra excepción anterior como causa.
        Para obtener la excepción original que provocó el error.
        Perderíamos el origen, el tipo y los detalles del error original.
        Porque hereda de Exception, por lo que Java obliga a gestionarla con try-catch o throws.
         */
        String[] puertos = {"8080","abc","70000"};

        for(String p : puertos){
            try {
                Configuracion.leerPuerto(p);
            }catch (ConfiguracionException e) {
                System.out.println(e.getMessage());
            }
        }

    }
}
