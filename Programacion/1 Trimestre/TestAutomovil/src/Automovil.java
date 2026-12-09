public class Automovil {

    private String marca, modelo;
    private int anio;
    public static int ANIO_PRIMER_AUTOMOVIL = 1886;

    public Automovil(String marca, String modelo, int anio) {
        setMarca(marca);
        setAnio(anio);
        setModelo(modelo);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if(marca.trim().isEmpty()){
            throw new IllegalArgumentException("La marca no puede estar vacía");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if(modelo.trim().isEmpty()){
            throw new IllegalArgumentException("El modelo no puede estar vacía");
        }
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio < ANIO_PRIMER_AUTOMOVIL){
            throw new IllegalArgumentException("El año del coche no puede ser menor al del primer automovil");
        }
        this.anio = anio;
    }

    public void mostrarInformacion(){
        System.out.println("Información mediante mostrarInformación " +
                "Automovil{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                '}');
    }

    @Override
    public String toString() {
        return "Automovil{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", anio=" + anio +
                '}';
    }
}
