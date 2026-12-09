import java.util.Objects;

public class CuentaAhorros extends Cuenta{

    private int intereses;

    public CuentaAhorros(int numeroCuenta, double saldo, String titular, int intereses) {
        super(numeroCuenta, saldo, titular);
        setIntereses(intereses);
    }

    public int getIntereses() {
        return intereses;
    }

    public void setIntereses(int intereses) {
        this.intereses = intereses;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        CuentaAhorros that = (CuentaAhorros) o;
        return getIntereses() == that.getIntereses();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getIntereses());
    }

    @Override
    public String toString() {
        return "CuentaAhorros{" +
                "intereses=" + intereses +
                '}';
    }

    public void aplicarInteres(){
        setSaldo(getSaldo() + (getSaldo() * intereses / 100));
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.print("{intereses= "+intereses+"}");
    }
}
