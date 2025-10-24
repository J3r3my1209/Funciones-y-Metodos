//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // objeto de la clase Persona
        PersonaEjemplo persona = new PersonaEjemplo("Juan", 25);

        // acceder a los atributos
        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Edad: " + persona.getEdad());

        // modificar los atributos
        persona.setNombre("Carlos");
        persona.setEdad(30);

        System.out.println("Nombre actualizado: " + persona.getNombre());
        System.out.println("Edad actualizada: " + persona.getEdad());
    }
}