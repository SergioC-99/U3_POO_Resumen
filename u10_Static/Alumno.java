package u10_Static;
public class Alumno {
    private static int totalAlumnos = 0;   // UNA copia, compartida por todos los alumnos
    private String nombre;                 // una copia POR alumno
    private int numero;

    public Alumno() {
        this("Sin nombre");                // delega: NO suma aquí (si no contaría doble)
    }

    // El constructor completo es el único que crea de verdad: aquí se suma.
    public Alumno(String nombre) {
        this.nombre = nombre;
        totalAlumnos++;                    // el atributo estático se usa sin this
        this.numero = totalAlumnos;        // cada alumno guarda "su" número
    }

    public String getNombre() { return nombre; }
    public int getNumero() { return numero; }

    // Estático: puede leer atributos estáticos, pero NO "nombre" ni "numero".
    public static int getTotalAlumnos() {
        return totalAlumnos;
        // return nombre;   // ERROR: non-static variable nombre cannot be referenced from a static context
    }
}
