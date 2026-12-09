public class TestEmpleado {

    static void main(String[] args) {

        Empleado[] empleados = {
                new Gerente("Papotico", "Gerentes", 20,10),
                new Desarrollador("Estopa", "Frontend", 30, "JavaScript")
        };

        for(Empleado e : empleados){
            e.mostrarInformacion();
            if(e instanceof Gerente){
                System.out.println("Salario del gerente: "+ ((Gerente) e).calcularSalarioTotal());
            }
        }


    }
}