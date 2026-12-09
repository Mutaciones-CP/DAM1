public class CuentaBancaria {

    private String titular;
    private double saldo;

    public CuentaBancaria(String titular, Double saldoInicial) {
        if(saldoInicial <= 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser menor o igual a cero");
        }
        if(titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede ser nulo ni estar vacio");
        }
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getTitular() {
        return titular;

    }

    public double getSaldo() {
        return saldo;

    }

    public void setTitular(String titular) {
        if(titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El titular no puede ser nulo ni estar vacio");
        }
        this.titular = titular;
    }

    @Override
    public String toString() {
        return "Titular: " + this.titular + " Saldo: " + this.saldo;
    }

    public void ingresar (double cantidad){
        if(cantidad <= 0){
            throw new IllegalArgumentException("La cantidad ingresada no puede ser negativa");
        }
        saldo += cantidad;
    }

    public void retirar (double cantidad){
        if(cantidad <=0){
            throw new IllegalArgumentException("La cantidad extraida no puede ser negativa");
        } else if (saldo - cantidad < 0) {
            throw new IllegalArgumentException("No tienes tanto dinero para extraer");
        }
        saldo -= cantidad;
    }
}
