public class Ciclista extends Deposrtista implements Exportable{

    private double kilometros;

    public Ciclista(String nombre, double kilometros) {
        super(nombre);
        this.kilometros = kilometros;
    }

    public double getKilometros() {
        return kilometros;
    }

    public void setKilometros(double kilometros) {
        this.kilometros = kilometros;
    }

    @Override
    public double calcularPuntuacion() {
        if(kilometros < 0 ){
            throw new IllegalArgumentException();
        }
        return kilometros/10;
    }

    @Override
    public String exportar() {
        return getNombre()+";"+calcularPuntuacion();
    }
}
