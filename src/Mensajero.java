public class Mensajero {

    // Método 1
    public void enviarMensaje(String texto) {
        System.out.println("Mensaje: " + texto);
    }

    // Método 2 (sobrecarga)
    public void enviarMensaje(String texto, String destinatario) {
        System.out.println("Mensaje para " + destinatario + ": " + texto);
    }

    // Método 3 (sobrecarga)
    public void enviarMensaje(String texto, int veces) {
        for (int i = 0; i < veces; i++) {
            System.out.println("Repetición " + (i + 1) + ": " + texto);
        }
    }

    public static void main(String[] args) {
        Mensajero m = new Mensajero();
        m.enviarMensaje("Hola");
        m.enviarMensaje("Buenos días", "María");
        m.enviarMensaje("¡Hola de nuevo!", 3);
    }
}
