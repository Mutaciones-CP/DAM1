public class TestVehiculo{

    static void main(String[] args) {

        Coche tucoche = new Coche("Citroen","C5",2012,24);

        Moto tumoto = new Moto("Yakisoba", "Amarilla", 2005, 30);

        tucoche.mostrarInformacion();

        tumoto.mostrarInformacion();

        System.out.println(tucoche.descripcionCorta());

        System.out.println(tumoto.descripcionCorta());
    }
}