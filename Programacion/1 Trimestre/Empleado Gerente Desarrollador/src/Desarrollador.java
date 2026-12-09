import java.util.Objects;

public class Desarrollador extends Empleado{

    private String lenguajeProgramacion;

    public Desarrollador(String nombre, String departamento, int salario, String lenguajeProgramacion) {
        super(nombre, departamento, salario);
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    public void setLenguajeProgramacion(String lenguajeProgramacion) {
        this.lenguajeProgramacion = lenguajeProgramacion;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Desarrollador that = (Desarrollador) o;
        return Objects.equals(getLenguajeProgramacion(), that.getLenguajeProgramacion());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getLenguajeProgramacion());
    }

    @Override
    public String toString() {
        return "Desarrollador{" +
                "lenguajeProgramacion='" + lenguajeProgramacion + '\'' +
                '}';
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Lenguaje de programacion: "+getLenguajeProgramacion());
    }
}
