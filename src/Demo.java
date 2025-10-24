public class Demo {

    public static void mensajeEstatico() {
        System.out.println("Soy un método estático");
    }

    public void metodoDeInstancia() {
        // Se puede llamar directamente
        mensajeEstatico();
    }

    public static void main(String[] args) {
        Demo d = new Demo();
        d.metodoDeInstancia();
    }
}
