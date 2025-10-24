public class Personas {
    String nombre;

    public Personas(String nombre) {
        this.nombre = nombre;
    }

    public void saludar() {
        System.out.println("Hola, soy " + nombre);
    }

    public static void metodoEstatico() {
        System.out.println("Soy un método estático");
    }

    public static void main(String[] args) {
        // Método estático
        Personas.metodoEstatico();

        // Método de instancia
        Personas p = new Personas("Byron");
        p.saludar();
    }
}

