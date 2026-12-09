import java.util.Objects;

public class Ordenador {

    private String marca, modelo;

    Procesador procesador;

    public Ordenador(String marca, String modelo, int nucleos) {
        this.marca = marca;
        this.modelo = modelo;
        this.procesador = new Procesador(nucleos);
    }

    public Ordenador(String marca, String modelo) {
        this(marca,modelo,4);
    }

    public Ordenador(){
        this("Desconocido" , "Desconocido");
    }


    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getProcesador() {
        return procesador.getNucleos();
    }

    public void setProcesador(Procesador procesador, int nucleos) {
        this.procesador = new Procesador (nucleos);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ordenador ordenador = (Ordenador) o;
        return Objects.equals(getMarca(), ordenador.getMarca()) && Objects.equals(getModelo(), ordenador.getModelo()) && Objects.equals(getProcesador(), ordenador.getProcesador());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMarca(), getModelo(), getProcesador());
    }

    @Override
    public String toString() {
        return "Ordenador{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", nucleos=" +  procesador.getNucleos() +
                '}';
    }




}
