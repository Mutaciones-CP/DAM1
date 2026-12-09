import java.util.Objects;

public class CuentaCorriente extends Cuenta{

    private double sobregiro;

    public CuentaCorriente(int numeroCuenta, double saldo, String titular, double sobregiro) {
        super(numeroCuenta, saldo, titular);
        setSobregiro(sobregiro);
    }

    public double getSobregiro() {
        return sobregiro;
    }

    public void setSobregiro(double sobregiro) {
        this.sobregiro = sobregiro;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CuentaCorriente that = (CuentaCorriente) o;
        return Double.compare(getSobregiro(), that.getSobregiro()) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getSobregiro());
    }

    @Override
    public String toString() {
        return "CuentaCorriente{" +
                "sobregiro=" + sobregiro +
                '}';
    }

    @Override
    public void retirar(double retira){
        if(retira <0 || getSaldo() + sobregiro < retira){
            throw new IllegalArgumentException("No pudes retira 0 € ni quedarte por debajo de tu sobregiro");
        }
        setSaldo(getSaldo()-retira);
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.print("{sobregiro= "+sobregiro+"}");
    }
}
