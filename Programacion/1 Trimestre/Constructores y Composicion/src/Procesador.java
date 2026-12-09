import java.util.Objects;

public class Procesador {

        private int nucleos;

        public Procesador(int nucleos) {
            this.nucleos = nucleos;
        }

        public int getNucleos() {
            return nucleos;
        }

        public void setNucleos(int nucleos) {
            this.nucleos = nucleos;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Procesador that = (Procesador) o;
            return getNucleos() == that.getNucleos();
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(getNucleos());
        }

        @Override
        public String toString() {
            return "Procesador{" +
                    "nucleos=" +nucleos +
                    '}' ;
        }
    }
