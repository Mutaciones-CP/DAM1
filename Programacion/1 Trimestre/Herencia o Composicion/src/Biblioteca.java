import java.util.Arrays;

public class Biblioteca {

    private String nombre;
    private Libro[] listaLibros = new Libro[5];

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public boolean agregarLibro(int fechaPublicacion, String editorial, String autor, String titulo){

        for(int i=0;i<listaLibros.length;i++){
            if(listaLibros[i] == null ){
                listaLibros[i] = new Libro(fechaPublicacion,editorial,autor,titulo);
                return true;
            }
        }
        return false;
    }

    public void mostrarLibros(){

        for( int i=0;i< listaLibros.length;i++){
            if(listaLibros[i] == null){
                continue;
            }
            System.out.println(listaLibros[i]);
        }
    }

}
