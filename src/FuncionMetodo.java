public class FuncionMetodo {

    //2. Qué es una función
    // Función
    public static int sumar(int a, int b) {
        return a + b;
    }

    // Método: dentro de una clase y asociada a un objeto
    public int multiplicar(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        // no necesita objeto
        int resultadoFuncion = sumar(4, 3);
        System.out.println("Resultado:  " + resultadoFuncion);

        //método, necesita un objeto de la clase
        FuncionMetodo ejemplo = new FuncionMetodo();
        int resultadoMetodo = ejemplo.multiplicar(4, 3);
        System.out.println("Resultado de método:  " + resultadoMetodo);
    }
}