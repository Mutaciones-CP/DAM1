import java.util.Objects;

public class SuscripcionFija extends Suscripcion{

    private double importe;

    public SuscripcionFija(String nombreUsuario, double importe) {
        super(nombreUsuario);
        setImporte(importe);
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        if(importe < 0){
            throw new IllegalArgumentException("La cuota no puede ser negativa");
        }
        this.importe = importe;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SuscripcionFija that = (SuscripcionFija) o;
        return getImporte() == that.getImporte();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getImporte());
    }

    @Override
    public String toString() {
        return "SuscripcionFija{" +
                "importe=" + importe +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                '}';
    }

    @Override
    public double calcularCuotaMensual(){
        return importe;
    }


}
