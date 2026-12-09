public class TestLibro{

        static void main(String[] args) {
            Libro libro = new Libro("Perplejo","Antonio", 2009);
            Libro libro_copia = new Libro("Perplejo","Antonio", 2009);

            System.out.println(libro == libro_copia ? "(con==) es verdadero" : "(con ==) es falso");
            System.out.println(libro.equals(libro_copia) ? "(con equals) es verdadero" : "(con equals) es falso");
            System.out.println("Equals(null): " + libro.equals(null));
            System.out.println("Equals(String): " + libro.equals("Hola"));
            System.out.println("Equals(libro): "+ libro.equals(libro));

            System.out.println("HashCode libro: " + libro.hashCode() );
            System.out.println("HashCode libro_copia: " + libro_copia.hashCode() );
        }
}