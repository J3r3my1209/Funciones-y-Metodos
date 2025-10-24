public class EjemploPersona {

    public void saludar() {
        System.out.println("¡Hola!");
    }

    public void presentarse() {
        // Llamamos al método saludar desde aquí
        saludar();
        System.out.println("Soy una persona.");
    }

    public static void main(String[] args) {
        EjemploPersona p = new EjemploPersona();
        p.presentarse();  // Ejecuta presentarse(), que a su vez llama a saludar()
    }
}
