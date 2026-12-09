import java.util.Objects;

public class Casa {
    private String direccion;

    public Casa(String direccion) {
        setDireccion(direccion);
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Casa casa = (Casa) o;
        return Objects.equals(getDireccion(), casa.getDireccion());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getDireccion());
    }

    @Override
    public String toString() {
        return "Casa{" +
                "direccion='" + direccion + '\'' +
                '}';
    }

    public class Habitacion{

        private String nombre;

        public Habitacion(String nombre) {
            this.nombre = nombre;
        }

        public void imprimir(){

            System.out.println("Habitacion: "+nombre+" Dirección: "+direccion);
        }

    }
    public static class Constructora{

        private String nombre;

        public Constructora(String nombre) {
            this.nombre = nombre;
        }

        public void imprimir(){
            System.out.println("Constructora: "+nombre);
        }
    }


}
