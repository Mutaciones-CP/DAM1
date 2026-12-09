import java.util.Objects;

public class Instrumento {

    private String nombre;

    public Instrumento(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Instrumento that = (Instrumento) o;
        return Objects.equals(getNombre(), that.getNombre());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getNombre());
    }

    @Override
    public String toString() {
        return "Instrumento{" +
                "nombre='" + nombre + '\'' +
                '}';
    }

    public void tocar(){
        System.out.println("Musica de Instrumento");
    }

    public void presentar(Instrumento i){
        System.out.println(i);
    }
}
