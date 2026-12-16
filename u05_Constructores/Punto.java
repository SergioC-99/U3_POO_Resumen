package u05_Constructores;
public class Punto {
    private int x;
    private int y;

    public Punto() {
        this(1);                       // salta a Punto(int)
        System.out.println("A");       // se ejecuta DESPUÉS de volver
    }

    public Punto(int x) {
        this(x, x * 2);                // salta a Punto(int, int)
        System.out.println("B");
    }

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
        System.out.println("C: " + x + ", " + y);   // lo primero que se imprime
    }
}
