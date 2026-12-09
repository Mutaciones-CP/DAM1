import java.util.Objects;

public class Bicicleta {

    private String marca;
    private Rueda ruedaDealantera, ruedaTrasera;

    public Bicicleta(String marca, int diametro) {
        this.marca = marca;
        setRuedaDealantera(diametro);
        setRuedaTrasera(diametro);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Rueda getRuedaDealantera() {
        return ruedaDealantera;
    }

    public void setRuedaDealantera(int diametro) {
        this.ruedaDealantera = new Rueda(diametro);
    }

    public Rueda getRuedaTrasera() {
        return ruedaTrasera;
    }

    public void setRuedaTrasera(int diametro) {
        this.ruedaTrasera = new Rueda(diametro);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Bicicleta bicicleta = (Bicicleta) o;
        return Objects.equals(getMarca(), bicicleta.getMarca()) && Objects.equals(getRuedaDealantera(), bicicleta.getRuedaDealantera()) && Objects.equals(getRuedaTrasera(), bicicleta.getRuedaTrasera());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getMarca(), getRuedaDealantera(), getRuedaTrasera());
    }

    @Override
    public String toString() {
        return "Bicicleta{" +
                "marca='" + marca + '\'' +
                ", ruedaDealantera=" + ruedaDealantera +
                ", ruedaTrasera=" + ruedaTrasera +
                '}';
    }
}
