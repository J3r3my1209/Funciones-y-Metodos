public class Ejemplo {

    public void decirHola() {
        System.out.println("Hola desde un método de instancia");
    }

    public static void main(String[] args) {
        // main es estático, por eso creamos un objeto para usar decirHola()
        Ejemplo e = new Ejemplo();
        e.decirHola();
    }
}
