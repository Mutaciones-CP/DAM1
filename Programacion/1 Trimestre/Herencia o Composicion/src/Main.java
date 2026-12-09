import javax.xml.transform.stream.StreamSource;

public class Main{

    /*
    Gato y Animal.              |   Es caso de herencia pues un gato es un animal
	Biblioteca y Libro.         |   Es caso de composicion pues una biblioteca tiene libros
	Gerente y Empleado.         |   Es caso de herencia pues un gerente es un tipo de empleado
	Bicicleta y Rueda.          |   Es un caso de composicion pues una bici tiene ruedas
	Estudiante y Asignatura.    |   Es un caso de composicion pues un estudiante cursa por ende tiene asignaturas

     */
    static void main(String[] args) {

        try{
            Bicicleta biciGuapa = new Bicicleta("Toyota", 0);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        Bicicleta biciChiquita = new Bicicleta("Mercedes", 1);

        System.out.println(biciChiquita);

        System.out.println();
        System.out.println();

        System.out.println("====BIBLIOTECA====");

        Biblioteca biblioteca1 = new Biblioteca("Mil Libros");

        /*
        Por como esta hecho primero va a comprobar todos los libros que se añadan a la biblioteca y luego imprimirá
        los que hayan pasado el filtro, es por eso que primero da el error y despues imprime los libros
         */
        agregarLibro(biblioteca1,1923,"DeBolsillo", "Venedict", "La vida e buena");
        agregarLibro(biblioteca1,2014,"DeBolsillo", "Eduardo", "La vida e mala");
        agregarLibro(biblioteca1,2020,"DeBolsillo", "Lucia", "La vida e ma o meno");
        agregarLibro(biblioteca1,2008,"DeBolsillo", "Ermenegildo", "La vida e una mierda");
        agregarLibro(biblioteca1,2000,"DeBolsillo", "Samuel", "La vida e lo mejor");
        agregarLibro(biblioteca1,2026,"DeBolsillo", "Esther", "La vida e lo que e");

        biblioteca1.mostrarLibros();
    }

    public static void agregarLibro(Biblioteca biblioteca1, int fechaPublicacion, String editorial, String autor, String titulo){

        if(!biblioteca1.agregarLibro(fechaPublicacion,editorial,autor,titulo)){
            System.out.println("La biblioteca está llena");
        }
    }
}
