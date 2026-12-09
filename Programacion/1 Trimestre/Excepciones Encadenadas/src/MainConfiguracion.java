public class MainConfiguracion {

    static void main(String[] args) {

        String[] puertos = {"8080","abc","70000"};

        for(String p : puertos){
            try {
                Configuracion.leerPuerto(p);
            }catch (ConfiguracionException e){

            }
        }

    }
}
