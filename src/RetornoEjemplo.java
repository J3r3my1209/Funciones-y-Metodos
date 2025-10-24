public class RetornoEjemplo {

    public static int cuadrado(int n) {
        return n * n; // retorna número
    }

    public static String saludar(String nombre) {
        return "Hola, " + nombre + "!"; // retorna texto
    }

    public static void mostrarMensaje() {
        System.out.println("Este método no retorna nada");
        // No necesita return
    }

    public static void main(String[] args) {
        System.out.println(cuadrado(5));         // 25
        System.out.println(saludar("Byron"));    // Hola, Byron!
        mostrarMensaje();
    }
}
