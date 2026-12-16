package u04_Objetos;
// CLASE: describe cómo es una figura (no es ninguna figura concreta).
public class Figura {
    private int numLados;
    private String color;

    public Figura(int numLados, String color) {
        this.numLados = numLados;
        this.color = color;
    }

    public int getNumLados() { return numLados; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}
