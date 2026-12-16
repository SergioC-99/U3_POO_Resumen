package u01_Clase;
// CLASE: plantilla. Aquí NO existe ninguna persona concreta, solo cómo es una persona.
public class Persona {

    // ---------- 1. ATRIBUTOS (el estado que tendrá cada objeto) ----------
    private String nombre;   // private: solo se toca desde dentro de la clase
    private int edad;

    // ---------- 2. CONSTRUCTOR (se ejecuta al hacer new) ----------
    // Se llama igual que la clase y NO tiene tipo de retorno (ni void).
    public Persona(String nombre, int edad) {
        this.nombre = nombre;   // this.nombre = atributo; nombre = parámetro
        this.edad = edad;
    }

    // ---------- 3. MÉTODOS (el comportamiento) ----------
    public void saludar() {
        // Usa los atributos del objeto que recibe el mensaje.
        System.out.println("Hola, soy " + nombre + " y tengo " + edad + " años.");
    }
}
