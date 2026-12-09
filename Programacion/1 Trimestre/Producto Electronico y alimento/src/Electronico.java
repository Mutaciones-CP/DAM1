import java.util.Objects;

public class Electronico extends Producto{

    private int garantia;

    public Electronico(String nombre, double precio, int cantidad, int garantia) {
        super(nombre, precio, cantidad);
        setGarantia(garantia);
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        if(garantia<0){
            throw new IllegalArgumentException("La garantia no puede ser menor a 0 meses");
        }
        this.garantia = garantia;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Electronico that = (Electronico) o;
        return getGarantia() == that.getGarantia();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getGarantia());
    }

    @Override
    public String toString() {
        return "Electronico{" +
                "garantia=" + garantia +
                '}';
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println("{garantia= "+garantia+" meses}");
    }
}
