public class Telefono implements Bluetooth, WiFi{

    /*java: types Bluetooth and WiFi are incompatible;
  class Telefono inherits unrelated defaults for conectar() from types Bluetooth and WiFi
     */
    @Override
    public void conectar(){
        WiFi.super.conectar();
        System.out.println("Señal conectada");
    }
}
