package u09_toString;
public class Libro {
    private String titulo;
    private int paginas;

    public Libro(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = paginas;
    }

    @Override                       // "estoy sobrescribiendo un método que ya existe"
    public String toString() {
        // DEVUELVE el texto (return); NO usa System.out.println.
        return "Libro{titulo='" + titulo + "', paginas=" + paginas + "}";
    }
}
