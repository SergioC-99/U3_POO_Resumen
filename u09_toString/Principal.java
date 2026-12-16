package u09_toString;
public class Principal {
    public static void main(String[] args) {
        LibroSinToString malo = new LibroSinToString("Quijote");
        System.out.println(malo);        // LibroSinToString@<número>  (inútil; el número varía)

        Libro l = new Libro("Quijote", 1200);
        System.out.println(l.toString());   // Libro{titulo='Quijote', paginas=1200}
        System.out.println(l);              // idéntico: println llama a toString() solo
        System.out.println("" + l);         // idéntico: la concatenación también
        System.out.println("Leyendo: " + l);// Leyendo: Libro{titulo='Quijote', paginas=1200}
    }
}
