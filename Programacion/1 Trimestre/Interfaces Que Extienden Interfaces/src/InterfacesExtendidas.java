public class InterfacesExtendidas{

    static void main(String[] args) {

        Cancion cancionBase = new Cancion();

        //Solo podría utilizar el metodo reproducir() pues es el asociado a esa interfaz
        Reproducible cancionReproducible = cancionBase;

        //Solo podría utilizar el metodo grabar() pues es el asociado a esa interfaz
        Grabable cancionGrabable = cancionBase;

        //Podria utilizar ambos metodos pues Multimedia exteiende a Reproducible y Grabable
        Multimedia cancionMultimedia = cancionBase;



    }
}