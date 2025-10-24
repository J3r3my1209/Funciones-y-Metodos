public class EjemploPaso {

    public static void cambiarValor(int x) {
        x = 10; // solo cambia la copia
    }

    public static void cambiarNombre(Personas p) {
        p.nombre = "Carlos"; // cambia el objeto referenciado
    }

    public static void main(String[] args) {
        int num = 5;
        cambiarValor(num);
        System.out.println("num = " + num); // sigue siendo 5

        Personas persona = new Personas("Ana");
        cambiarNombre(persona);
        System.out.println("nombre = " + persona.nombre); // cambia a Carlos
    }
}

class Persona {
    String nombre;
    Persona(String nombre) { this.nombre = nombre; }
}
