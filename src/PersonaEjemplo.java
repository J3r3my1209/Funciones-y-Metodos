public class PersonaEjemplo {

    //4. Encapsular métodos y atributos
    // atributos privados, no se pueden acceder directamente desde fuera de la clase
    private String nombre;
    private int edad;

    // constructor, permite crear objetos y asignar valores iniciales
    public PersonaEjemplo(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // método para obtener el nombre (getter)
    public String getNombre() {
        return nombre;
    }

    // método para cambiar el nombre (setter)
    public void setNombre(String nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    // Método para obtener la edad (getter)
    public int getEdad() {
        return edad;
    }

    // Método para cambiar la edad (setter)
    public void setEdad(int nuevaEdad) {
        if (nuevaEdad > 0) { // validación
            this.edad = nuevaEdad;
        } else {
            System.out.println("edad incorrecta, solo mayor a 0");
        }
    }
}