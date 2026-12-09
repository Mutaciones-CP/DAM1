public class Pelicula {

    private String titulo, director;
    private int minutos;

    public Pelicula(String titulo, String director, int minutos) {
        setTitulo(titulo);
        setMinutos(minutos);
        setDirector(director);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDirector() {
        return director;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setTitulo(String titulo) {
        if(titulo.trim().isEmpty()){
            throw new IllegalArgumentException("El titulo no puede estar vacío ni ser nulo");
        }
        this.titulo = titulo;
    }

    public void setDirector(String director) {
        if(director.trim().isEmpty()){
            throw new IllegalArgumentException("El director no puede estar vacio ni ser nulo");
        }
        this.director = director;
    }

    public void setMinutos(int minutos) {
        if(minutos < 1){
            throw new IllegalArgumentException("La duración no puede ser menor o igual a 0");
        }
        this.minutos = minutos;
    }

    public void mostrarInformacion(){

        System.out.println("Mensaje mediante mostrarInformacion:" +
                "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", minutos=" + minutos +
                '}');
    }
    @Override
    public String toString() {
        return "Pelicula{" +
                "titulo='" + titulo + '\'' +
                ", director='" + director + '\'' +
                ", minutos=" + minutos +
                '}';
    }
}


