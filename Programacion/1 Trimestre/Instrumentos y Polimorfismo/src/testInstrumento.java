public class testInstrumento {
    static void main(String[] args) {

        Instrumento listaInstrumentos[] = {
                new Bateria("Bateria"),
                new Guitarra("Guitarra"),
                new Instrumento("Instrumento")
        };

        for (Instrumento i : listaInstrumentos){

            i.tocar();
            if(i instanceof Bateria){
                Bateria b = (Bateria) i;
                b.golpearPlatillo();
            }
            /*
            java: cannot find symbol
            symbol:   method golpearPlatillo()
            location: variable i of type Instrumento
            i.golpearPlatillo();
            Da error porque el array es de Instrumentos y tocarPlatillo() es un metodo propio de Bateria por lo que solo las baterias pueden usarlo.
             */
            i.presentar(i);
            System.out.println();
        }
        try {
            Bateria guitarraBateria = (Bateria) listaInstrumentos[1];
        }catch (ClassCastException c){
            System.out.println(c.getMessage());
            //class Guitarra cannot be cast to class Bateria (Guitarra and Bateria are in unnamed module of loader 'app')
        }
    }
}