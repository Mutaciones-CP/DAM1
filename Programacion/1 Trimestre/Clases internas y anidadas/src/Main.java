public class Main{

    static void main(String[] args) {

        Casa casa = new Casa("Avenida principal 30");

        Casa.Habitacion salon = casa.new Habitacion("salon");

        salon.imprimir();

        Casa.Constructora constructora = new Casa.Constructora("Construcciones Perdiz");

        constructora.imprimir();
    }
}