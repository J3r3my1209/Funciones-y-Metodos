public class EjemploLlamado {

    public static void main(String[] args) {
        // Método estático: pertenece a la clase Math
        double raiz = Math.sqrt(16);
        System.out.println("Raíz cuadrada de 16: " + raiz);

        // Método de instancia: pertenece al objeto String
        String texto = "hola";
        System.out.println("Texto en mayúsculas: " + texto.toUpperCase());
    }
}
