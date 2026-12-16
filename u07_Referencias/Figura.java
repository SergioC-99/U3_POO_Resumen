package u07_Referencias;
public class Figura {
    private int numLados;
    private String color;

    public Figura(int numLados, String color) {
        this.numLados = numLados;
        this.color = color;
    }

    public int getNumLados() { return numLados; }
    public void setNumLados(int numLados) { this.numLados = numLados; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
}
