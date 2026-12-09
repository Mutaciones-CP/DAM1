import java.util.Objects;

public class SuscripcionPorUso extends Suscripcion{

    private double gigasConsumidos, precioPorGiga;

    public SuscripcionPorUso(String nombreUsuario, double gigasConsumidos, double precioPorGiga) {
        super(nombreUsuario);
        setGigasConsumidos(gigasConsumidos);
        setPrecioPorGiga(precioPorGiga);
    }

    public double getGigasConsumidos() {
        return gigasConsumidos;
    }

    public void setGigasConsumidos(double gigasConsumidos) {
        if(gigasConsumidos<0){
            throw new IllegalArgumentException("No pueden haber menos de 0 gigas consumidos");
        }
        this.gigasConsumidos = gigasConsumidos;
    }

    public double getPrecioPorGiga() {
        return precioPorGiga;
    }

    public void setPrecioPorGiga(double precioPorGiga) {
        if(precioPorGiga<0){
            throw new IllegalArgumentException("Los gigas no pueden costar menos de 0€");
        }
        this.precioPorGiga = precioPorGiga;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SuscripcionPorUso that = (SuscripcionPorUso) o;
        return Double.compare(getGigasConsumidos(), that.getGigasConsumidos()) == 0 && Double.compare(getPrecioPorGiga(), that.getPrecioPorGiga()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getGigasConsumidos(), getPrecioPorGiga());
    }

    @Override
    public String toString() {
        return "SuscripcionPorUso{" +
                "gigasConsumidos=" + gigasConsumidos +
                ", precioPorGiga=" + precioPorGiga +
                ", nombreUsuario='" + nombreUsuario + '\'' +
                '}';
    }

    @Override
    public double calcularCuotaMensual(){
        return precioPorGiga * gigasConsumidos;
    }
}
