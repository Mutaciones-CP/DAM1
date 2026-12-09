import java.util.Objects;

public class Libro {

    private int fechaPublicacion;
    private String editorial, autor, titulo;

    public Libro(int fechaPublicacion, String editorial, String autor, String titulo) {
        setFechaPublicacion(fechaPublicacion);
        setEditorial(editorial);
        setAutor(autor);
        setTitulo(titulo);
    }

    public int getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(int fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Libro libro = (Libro) o;
        return getFechaPublicacion() == libro.getFechaPublicacion() && Objects.equals(getEditorial(), libro.getEditorial()) && Objects.equals(getAutor(), libro.getAutor()) && Objects.equals(getTitulo(), libro.getTitulo());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getFechaPublicacion(), getEditorial(), getAutor(), getTitulo());
    }

    @Override
    public String toString() {
        return "Libro{" +
                "fechaPublicacion=" + fechaPublicacion +
                ", editorial='" + editorial + '\'' +
                ", autor='" + autor + '\'' +
                ", titulo='" + titulo + '\'' +
                '}';
    }
}
