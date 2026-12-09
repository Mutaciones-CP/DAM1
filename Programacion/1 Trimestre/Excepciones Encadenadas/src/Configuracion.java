public class Configuracion {


    static int leerPuerto(String texto) throws ConfiguracionException{

        int textoNumero = 0;

        try {
            textoNumero = Integer.parseInt(texto);
        }catch (NumberFormatException e){
            throw new ConfiguracionException("<Puerto no valido: " + texto + ">", e);
        }
        if(textoNumero<1 || textoNumero>65535){
            throw new ConfiguracionException("Puerto fuera de rango");
        }

        return textoNumero;
    }
}
