import java.util.Objects;

public class Rueda {

    private int diametro;

    public Rueda(int diametro) {
        setDiametro(diametro);
    }

    public int getDiametro() {
        return diametro;
    }

    public void setDiametro(int diametro) {
        if(diametro < 1){
            throw new IllegalArgumentException("El diametro de la rueda no puede ser menor a 1");
        }
        this.diametro = diametro;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Rueda rueda = (Rueda) o;
        return getDiametro() == rueda.getDiametro();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getDiametro());
    }

    @Override
    public String toString() {
        return
                "{diametro=" + diametro +
                '}';
    }
}
