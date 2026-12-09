public abstract class Deposrtista {

    private String nombre;

    public Deposrtista(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularPuntuacion();

    @Override
    public String toString() {
        return "Deposrtista{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
