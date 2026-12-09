import java.util.Scanner;

public class EjemploExcepciones {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        String texto;

        System.out.println("Dame un numero:");
        texto = sc.nextLine();


        try{
            numero = Integer.parseInt(texto);
        }catch(NumberFormatException n){
            System.out.println(n.getMessage());
        }

    }
}
