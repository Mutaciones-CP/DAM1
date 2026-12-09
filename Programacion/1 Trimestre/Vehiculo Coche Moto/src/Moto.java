import java.util.Objects;

public class Moto extends Vehiculo{

    private int cilindrada;

    public Moto(String marca, String modelo, int anio, int cilindrada) {
        super(marca, modelo, anio);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Moto moto = (Moto) o;
        return getCilindrada() == moto.getCilindrada();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getCilindrada());
    }

    @Override
    public String toString() {
        return "Moto{" +
                "cilindrada=" + cilindrada +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                '}';
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("Cilindrada: "+getCilindrada());
    }

}
