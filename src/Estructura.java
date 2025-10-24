public class Estructura {

    // 3. Estructura de una función o método

    // Función estática, pertenece a la clase y devuelve un entero
    public static int sumar(int a, int b) {
        return a + b;
        // return: devuelve la suma
    }

    // Método no estático, pertenece al objeto y devuelve un número entero
    public int restar(int a, int b) {
        return a - b;
        // return: devuelve la resta
    }

    // Método void, no devuelve nada
    public void saludar() {
        System.out.println("Hola Clase");
    }

    public static void main(String[] args) {
        // no necesita objeto
        int resultadoSuma = sumar(5, 3);
        System.out.println("Resultado de la función: " + resultadoSuma);

        // Crear un objeto
        Estructura ejemplo = new Estructura();

        //Método con Objeto
        int resultadoResta = ejemplo.restar(5, 3);
        System.out.println("Resultado: " + resultadoResta);

        //método void
        ejemplo.saludar();
    }
}