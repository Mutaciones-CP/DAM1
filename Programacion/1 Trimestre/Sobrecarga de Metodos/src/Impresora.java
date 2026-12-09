public class Impresora {

    public void imprimir ( int numero){
        System.out.println(numero);
    }
    public void imprimir ( double numero){
        System.out.println(numero);
    }
    public void imprimir (String texto){
        System.out.println(texto);
    }
    public void imprimir (String texto, int veces){
        for(int i = 0 ; i<veces ; i++) {
            System.out.println(texto);
        }
    }
    /*Nos da error ya que las funciones sobrecargadas se diferencian mediante la cantidad de variables que le enviamos
    * y su tipo, por eso aunque devuelva un String en vez de ser void sigue dando error
    public String imprimir (int numero){return System.out.println(numero)}*/
}
