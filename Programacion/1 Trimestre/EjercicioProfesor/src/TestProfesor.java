class TestProfesor {

    static void main(String[] args) {

        Profesor profesor = new Profesor("Javier", "Informatica", 30);

        profesor.mostrarInformacion();

        System.out.println(profesor);
        try {
            profesor.setSalario(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            profesor.setNombre(" ");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            profesor.setDepartamento(" ");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}