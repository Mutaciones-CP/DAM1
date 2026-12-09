import java.util.Arrays;

public class MainComparable{

    static void main(String[] args) {

        Corredor[] listaCorredores = {
                new Corredor("Izan", 300),
                new Corredor("Raul", 200),
                new Corredor("Pedrito", 500),
                new Corredor("Muñoz", 350),
                new Corredor("Schibli",199)
        };

        System.out.println(Arrays.toString(listaCorredores));
        Arrays.sort(listaCorredores);
        System.out.println(Arrays.toString(listaCorredores));

    }
}