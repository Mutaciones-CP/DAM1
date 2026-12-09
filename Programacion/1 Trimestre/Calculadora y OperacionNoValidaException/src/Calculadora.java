import java.lang.classfile.instruction.ReturnInstruction;
import java.util.Objects;

public class Calculadora {
    private int a,b;
    private String operacion;

    public Calculadora(int a, int b, String operacion) {
        this.a = a;
        this.b = b;
        this.operacion = operacion;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion){
        this.operacion = operacion;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Calculadora that = (Calculadora) o;
        return a == that.a && b == that.b && Objects.equals(operacion, that.operacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, operacion);
    }

    @Override
    public String toString() {
        return "Calculadora{" +
                "a=" + a +
                ", b=" + b +
                ", operacion='" + operacion + '\'' +
                '}';
    }

    public int calcular () throws OperacionNoValidaException{

        if (!operacion.equals("suma") && !operacion.equals("resta") && !operacion.equals("multiplicacion") && !operacion.equals("division")) {
            throw new OperacionNoValidaException();
        }

        if(operacion.equals("suma")) return a+b;
        if(operacion.equals("resta")) return a-b;
        if(operacion.equals("multiplicacion")) return a*b;
        if(b == 0) throw new ArithmeticException();
        return a/b;

    }
}
