package u05_Constructores;
public class Persona {
    private String nombre;
    private String apellido;
    private int edad;

    // Constructor 1: sin parámetros. Delega en el completo con valores por defecto.
    public Persona() {
        this("Sin nombre", "", 0);          // this(...) SIEMPRE primera línea
    }

    // Constructor 2: dos parámetros. Delega en el completo con edad 0.
    public Persona(String nombre, String apellido) {
        this(nombre, apellido, 0);
    }

    // Constructor 3: el COMPLETO. Es el único que hace el trabajo.
    public Persona(String nombre, String apellido, int edad) {
        setNombre(nombre);       // usamos los setters: así las comprobaciones
        setApellido(apellido);   // están en UN solo sitio
        setEdad(edad);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad < 0) {      // regla: la edad no puede ser negativa
            this.edad = 0;
        } else {
            this.edad = edad;
        }
    }
}
