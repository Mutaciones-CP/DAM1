public class TestPelicula{
    static void main(String[] args) {
        Pelicula peli1 = new Pelicula("Interestellar", "Paco", 4);

        peli1.mostrarInformacion();

        System.out.println(peli1);
        try{
            peli1.setDirector(" ");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try{
            peli1.setTitulo(" ");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try{
            peli1.setMinutos(0);
        }catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
