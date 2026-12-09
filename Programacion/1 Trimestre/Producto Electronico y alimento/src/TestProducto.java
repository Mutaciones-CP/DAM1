public class TestProducto {

    static void main(String[] args) {

        try {
            Producto cuchillo1 = new Producto("Cuchillo", 35, -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Producto cuchillo2 = new Producto("Cuchillo", -35, 1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Producto triciclo = new Producto("Triciclo", 45, -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try{
            Electronico microondas = new Electronico("Samsung",24.5,2,-5);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            Electronico frigorifico = new Electronico("Samsung",24.5,2,4);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try{
            Alimento patata = new Alimento("Patata", 1.5,7,2026,5,30);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        

    }
}