public class Futbolista extends Deposrtista implements Comparable<Futbolista> , Exportable{

    private int goles;

    public Futbolista(String nombre, int goles) {
        super(nombre);
        this.goles = goles;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        if(goles<0){
            throw new IllegalArgumentException();
        }
        this.goles = goles;
    }

    @Override
    public int compareTo(Futbolista o) {
        return Integer.compare(this.goles,o.goles);
    }

    @Override
    public double calcularPuntuacion() {
        return goles*3;
    }

    @Override
    public String exportar() {
        return getNombre()+";"+calcularPuntuacion();
    }

    @Override
    public String toString() {
        return "Futbolista{" +
                "nombre=" + getNombre() +
                "{" +
                "goles=" + goles +
                '}';
    }
}
