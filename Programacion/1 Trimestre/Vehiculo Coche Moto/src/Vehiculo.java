import java.util.Objects;

public class Vehiculo {

    protected String marca, modelo;
    protected int anio;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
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

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehiculo vehiculo = (Vehiculo) o;
        return getAnio() == vehiculo.getAnio() && Objects.equals(getMarca(), vehiculo.getMarca()) && Objects.equals(getModelo(), vehiculo.getModelo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMarca(), getModelo(), getAnio());
    }

    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                '}';
    }

    public void mostrarInformacion(){
        System.out.println("Marca: "+ getMarca()+" Modelo: "+ getModelo()+" Año: "+getAnio());
    }

    public final String descripcionCorta(){
        return "Modelo: "+getModelo()+" Marca: "+getMarca();
    }
}
