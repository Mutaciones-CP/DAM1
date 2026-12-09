public class Bateria extends Instrumento{

    public Bateria(String nombre) {
        super(nombre);
    }

    @Override
    public void tocar(){
        System.out.println("Sonido de Batería");
    }

    @Override
    public String toString() {
        return "Bateria{"+ getNombre() +"}";
    }

    public void golpearPlatillo(){
        System.out.println("Sonido de platillo");
    }
}
