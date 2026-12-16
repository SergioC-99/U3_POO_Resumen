package u01_Clase;
// Principal NO es un "objeto": es otra clase que contiene el main (punto de entrada).
public class Principal {
    public static void main(String[] args) {
        // Persona (la clase) se usa aquí como TIPO de la variable.
        // new Persona(...) CREA el objeto; la variable guarda su referencia.
        Persona p = new Persona("Avelino", 68);
        p.saludar();   // Salida: Hola, soy Avelino y tengo 68 años.
    }
}
