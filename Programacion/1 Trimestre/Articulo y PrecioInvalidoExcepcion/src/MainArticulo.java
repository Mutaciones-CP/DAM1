public class MainArticulo {
    static void main(String[] args) {

        Articulo articulo = new Articulo("Patata", 23.5);


        try{
            articulo.actualizarPrecio(-5);
        }catch (PrecioInvalidoExcepcion e){
            System.out.println(e.getMessage());
        }
        articulo.actualizarPrecio(12.10);


    }
}