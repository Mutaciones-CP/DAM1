public class Caja {

    private String contendido = " ";

    public Caja(String contendido) {
        this.contendido = contendido;
    }

    public String getContendido() {
        return contendido;
    }

    public void setContendido(String contendido) {
        this.contendido = contendido;
    }

    @Override
    public String toString() {
        return "Caja{" +
                "contendido='" + contendido + '\'' +
                '}';
    }
}
