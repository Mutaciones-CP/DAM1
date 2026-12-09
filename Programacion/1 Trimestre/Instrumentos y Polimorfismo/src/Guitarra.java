public class Guitarra extends Instrumento{

    public Guitarra(String nombre) {
        super(nombre);
    }

    @Override
    public String toString() {
        return "Guitarra{"+getNombre()+"}";
    }

    @Override
    public void tocar(){
        System.out.println("Sonido de guitarrica");
    }
}
