public class Calculadora {

    // Método estático
    public static int sumar(int a, int b) {
        return a + b;
    }

    // Método de instancia
    public int multiplicar(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        // Llamada a método estático (sin crear objeto)
        System.out.println("Suma: " + Calculadora.sumar(3, 4));

        // Llamada a método de instancia (requiere objeto)
        Calculadora calc = new Calculadora();
        System.out.println("Multiplicación: " + calc.multiplicar(3, 4));
    }
}
