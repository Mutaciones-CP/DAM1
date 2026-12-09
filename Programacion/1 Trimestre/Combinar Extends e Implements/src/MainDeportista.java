import java.util.Arrays;

public class  MainDeportista {

    static void main(String[] args) {

        Futbolista[] goleadores = {
                new Futbolista("Rimaldo", 4),
                new Futbolista("Ronaldo", 15),
                new Futbolista("Silva", 8)
        };

        Arrays.sort(goleadores);
        System.out.println(Arrays.toString(goleadores));

        Exportable[] deportistas = {
                new Ciclista("Paco", 200),
                new Futbolista("Cubarsí", 3),
                new Ciclista("Sabrina", 100)
        };

        for( Exportable e : deportistas){
            System.out.println(e.exportar());
        }
    }
}
