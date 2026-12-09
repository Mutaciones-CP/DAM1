public class Ave implements Volador{

    public void volar() {
        System.out.println("Pajaro volando");
    }


    @Override
    public void despegar() {
        Volador.super.despegar();
    }
}
