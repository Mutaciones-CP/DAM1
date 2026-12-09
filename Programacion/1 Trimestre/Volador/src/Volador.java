public interface Volador {

    int ALTURA_MAXIMA_METROS = 1200;


    public abstract void volar();

    public default void aterrizar(){
        System.out.println("Aterrizando...");
    }

    public default void despegar(){
        anunciar("Despegando...");
    }

    private void anunciar(String mensaje){
        System.out.println(mensaje);
    }

    static void descripcion(){
        System.out.println("E una cosa que vuela");
    }
}
