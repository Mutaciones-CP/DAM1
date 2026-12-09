public class Estudiante {
    private int edad;
    private double nota;
    private String nombre;
    private static int totalEstudiantes = 0;

    public Estudiante(int edad, double nota, String nombre) {
        setEdad(edad);
        setNombre(nombre);
        setNota(nota);
        totalEstudiantes++;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public double getNota() {
        return nota;
    }
    public void setNota(double nota) {
        if(nota <0 || nota > 10){
            throw new IllegalArgumentException("La nota ha de estar entre 0 y 10");
        }
        this.nota = nota;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    @Override
    public String toString() {
        return "Estudiante{" +
                "edad=" + edad +
                ", nota=" + nota +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
