import java.time.LocalDate;
import java.util.Locale;
import java.util.Objects;

public class Alimento extends Producto{

    private LocalDate caduca;

    public Alimento(String nombre, double precio, int cantidad, int anio, int mes, int dia) {
        super(nombre, precio, cantidad);
        setCaduca(anio,mes,dia);
    }

    public LocalDate getCaduca() {
        return caduca;
    }

    public void setCaduca(int anio, int mes, int dia) {
        this.caduca = LocalDate.of(anio,mes,dia);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Alimento alimento = (Alimento) o;
        return Objects.equals(getCaduca(), alimento.getCaduca());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getCaduca());
    }

    @Override
    public String toString() {
        return "Alimento{" +
                "caduca=" + caduca +
                '}';
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("{caduca="+caduca+'}');
    }
}
