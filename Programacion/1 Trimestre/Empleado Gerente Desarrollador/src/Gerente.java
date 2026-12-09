import java.util.Objects;

    /*Si los atributos de Empleado fueran protected en lugar de private,
    Gerente podría acceder directamente a ellos mediante la herencia,
    sin necesidad de utilizar getters y setters.*/
public class Gerente extends Empleado{

    private int bono;

    public Gerente(String nombre, String departamento, int salario, int bono) {
        super(nombre, departamento, salario);
        this.bono = bono;
    }

    public int getBono() {
        return bono;
    }

    public void setBono(int bono) {
        this.bono = bono;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Gerente gerente = (Gerente) o;
        return getBono() == gerente.getBono();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getBono());
    }

    public int calcularSalarioTotal(){

        return getSalario() + this.bono;
    }

    @Override
    public String toString() {
        return "Gerente{" +
                "bono=" + bono +
                '}';
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Bono: "+ getBono());
    }
}
