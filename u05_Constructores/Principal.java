package u05_Constructores;
public class Principal {
    public static void main(String[] args) {
        Persona p1 = new Persona();                     // Sin nombre, "", 0
        Persona p2 = new Persona("Ana", "Ruiz");        // edad 0
        Persona p3 = new Persona("Luis", "Gil", -4);    // el setter corrige a 0
        System.out.println(p1.getNombre() + " / " + p2.getNombre() + " / " + p3.getEdad());
        // Sin nombre / Ana / 0

        // Orden de ejecución con this(...): el constructor más completo termina primero.
        new Punto();
        // Salida:
        // C: 1, 2     (Punto(int,int) acaba primero)
        // B           (luego acaba Punto(int))
        // A           (por último, Punto())

        new Punto(4);
        // C: 4, 8
        // B
    }
}
