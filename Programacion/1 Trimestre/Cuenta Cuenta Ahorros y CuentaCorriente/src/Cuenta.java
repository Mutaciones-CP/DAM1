import java.util.Objects;

public class Cuenta {

    private int numeroCuenta;
    private double saldo;
    private String titular;

    public Cuenta(int numeroCuenta, double saldo, String titular) {
        setNumeroCuenta(numeroCuenta);
        setSaldo(saldo);
        setTitular(titular);
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cuenta cuenta = (Cuenta) o;
        return getNumeroCuenta() == cuenta.getNumeroCuenta() && Double.compare(getSaldo(), cuenta.getSaldo()) == 0 && Objects.equals(getTitular(), cuenta.getTitular());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNumeroCuenta(), getSaldo(), getTitular());
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "numeroCuenta=" + numeroCuenta +
                ", saldo=" + saldo +
                ", titular='" + titular + '\'' +
                '}';
    }

    public void ingresar(double ingreso){
        if(ingreso <= 0){
            throw new IllegalArgumentException("No se pueden ingresar cero o menos €");
        }
        setSaldo(saldo + ingreso);
    }

    public void retirar(double retira){
        if(retira <= 0 || retira > saldo){
            throw new IllegalArgumentException("No puedes retirar 0 € o quedarte con menos de 0 €");
        }
        setSaldo(saldo -retira);
    }

    public void mostrarInformacion(){
        System.out.println("Cuenta{" +
                "numeroCuenta=" + numeroCuenta +
                ", saldo=" + saldo +
                ", titular='" + titular + '\'' +
                '}');
    }
}

