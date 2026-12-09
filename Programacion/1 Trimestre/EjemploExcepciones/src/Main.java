import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String texto;
        int entero = 0;
        boolean correcto = false;
        int[] array = new int[5];

        //si hubiese dos errores antes de proporcionar un dato correcto el finally se ejecutaria un total de tres veces
        do {
            System.out.println("Dame un numero entero:");
            texto = sc.nextLine();

            try {
                entero = Integer.parseInt(texto);
                array[entero] = 2;
                correcto = true;
            }catch (NumberFormatException e){
                System.out.println(e.getMessage());
            }catch (IndexOutOfBoundsException e) {
                System.out.println(e.getMessage());
            }finally {
                System.out.println("<<Fin de la lectura>>");
            }
        }while(!correcto);

        /*
        java: exception java.lang.NumberFormatException has already been caught
        las excepciones especificas tienen que ir delante de las generales porque si no las generales capturaran el error que
        queremos capturar con las excepciones mas especificas
         */
        try{

        }catch(NumberFormatException e){

        }catch (Exception e){

        }

    }
}