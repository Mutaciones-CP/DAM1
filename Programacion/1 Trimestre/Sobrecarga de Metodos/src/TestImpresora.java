public class TestImpresora {
    static void main(String[] args) {

        Impresora impresora = new Impresora();

        int numero = 2;
        double numero_double = 2.5;
        String texto = "Texto";

        impresora.imprimir(numero);
        impresora.imprimir(texto);
        impresora.imprimir(numero_double);
        impresora.imprimir(texto,numero);
        
    }
}
