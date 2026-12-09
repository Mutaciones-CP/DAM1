import com.sun.jdi.request.MonitorWaitedRequest;

public class Main{

    static void main(String[] args) {
        Ordenador ordenador1 = new Ordenador("Asus", "ATX", 5);
        System.out.println(ordenador1);

        Ordenador ordenador2 = new Ordenador("HP", "mini-ATX");
        System.out.println(ordenador2);

        Ordenador ordenador3 = new Ordenador();
        System.out.println(ordenador3);

        /*
        java: constructor Monitor in class Monitor cannot be applied to given types;
        required: int
        found:    no arguments
        al haber creado nuestro constructor en la clase Monitor ya no tenemos un monito por defecto
         y como no tenemos espceificado un constructor sin parametros pues nos da error
        Monitor monitor = new Monitor();
         */
        

    }
}