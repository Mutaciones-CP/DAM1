public class TestEstudiante {

    static void main(String[] args) {

        try {
            Estudiante pablo = new Estudiante(18, 0, "Pablo");
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            Estudiante pepe = new Estudiante(19, 10, "Pepe");
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            Estudiante paco = new Estudiante(20, 7, "Paco");
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try {
            Estudiante patricia = new Estudiante(17, 10.5, "Patricia");
        } catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        System.out.println(Estudiante.totalEstudiantes);
    }
}
