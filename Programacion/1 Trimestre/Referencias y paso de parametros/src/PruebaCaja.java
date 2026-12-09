public class PruebaCaja {
    static void main(String[] args) {

        int n = 2;
        Caja original = new Caja("Contenido original");

        System.out.println(original);
        //Va a cambiar el contenido de "original"
        modificar(original);
        System.out.println(original);

        /*Vamos a crear un objeto con el contenido de "contenido" y vamos a asignarle un nuevo objeto que desaparecera
        al terminar el metodo*/
        reasignar(original);
        System.out.println(original);

        /*Al no ser una variable que apunte a una dirección de memoria sino que muestra el valor que contiene
        la modificacion se queda en el metodo pues aunque se llamen igual son realmente variables que apuntan
        a posiciones d ememoria distintas*/
        incrementar(n);
        System.out.println(n);


        Caja a = new Caja("libros");
        Caja b = a;
        b.setContendido("Contenido modificado");
        System.out.println(a);

        Caja c = null;
        try{
            c.getContendido();
        }catch (NullPointerException e){
            System.out.println("No pudes tener un objeto nulo porque tenemos estipulado un constructor");
        }

        /*Modificar contenido cambia el valor de nuestra caja original porque la variable creada en el metodo apunta
        a la misma dirección de memoria, en reasignar al crear un nuevo objeto con su propia dirección de memoria
        los cambios se quedan en ese metodo con ese nuevo objeto*/
    }
    static void modificar(Caja c){
        c.setContendido("contenido cambiado");
    }
    static void reasignar(Caja c){
        c = new Caja("nueva");
    }
    static void incrementar(int n){
        n += 10;
    }
}