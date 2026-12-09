import java.util.Locale;

public class Profesor {

    private String nombre, departamento;
    private int salario;

    public Profesor(String nombre, String departamento, int salario) {
        setDepartamento(departamento);
        setNombre(nombre);
        setSalario(salario);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        if(departamento.trim().isEmpty()){
            throw new IllegalArgumentException("Departamento no puede estar vacio");
        }
        this.departamento = departamento;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        if(salario < 0){
            throw new IllegalArgumentException("El salario no puede ser menor a 0");
        }
        this.salario = salario;
    }

    public void mostrarInformacion(){
        System.out.println("Información mediante mostratInformacion "+
                "Profesor{" +
                "nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                '}' );
    }

    @Override
    public String toString() {
        return "Profesor{" +
                "nombre='" + nombre + '\'' +
                ", departamento='" + departamento + '\'' +
                ", salario=" + salario +
                '}';
    }
}
