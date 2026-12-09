public class Avion implements Volador{

    public void volar(){
        System.out.println("Avion volando");
    }

    @Override
    public void aterrizar() {
        System.out.println("Avion aterrizando...");;
    }

    @Override
    public void despegar() {
        Volador.super.despegar();
    }
}
