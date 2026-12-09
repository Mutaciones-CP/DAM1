public class AutomovilTest{

    void main(String[] args) {
        Automovil pitufineta = new Automovil("Mercedes", "Benz", 2015);

        try {
            pitufineta.setAnio(1850);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        System.out.println(Automovil.ANIO_PRIMER_AUTOMOVIL);

        System.out.println(pitufineta);

    }
}
