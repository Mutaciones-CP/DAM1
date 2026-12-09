import java.util.Objects;

public class Empleado {

    private String nombre, departamento;
    private int salario;

    public Empleado(String nombre, String departamento, int salario) {
        this.nombre = nombre;
        this.departamento = departamento;
        this.salario = salario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Empleado empleado = (Empleado) o;
        return getSalario() == empleado.getSalario() && Objects.equals(getNombre(), empleado.getNombre()) && Objects.equals(getDepartamento(), empleado.getDepartamento());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNombre(), getDepartamento(), getSalario());
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                '}';
    }

    public void mostrarInformacion(){

        System.out.println("Empleado{" +
                "nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                '}');
    }
}
