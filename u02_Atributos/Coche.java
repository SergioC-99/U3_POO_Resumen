package u02_Atributos;
public class Coche {
    // ---- Atributos de INSTANCIA: cada coche tiene los suyos ----
    private String marca;               // sin inicializar -> null
    private int kilometros;             // sin inicializar -> 0
    private boolean arrancado;          // sin inicializar -> false
    private double deposito = 50.0;     // inicializado en la declaración

    // ---- Atributo ESTÁTICO: uno solo para toda la clase ----
    private static int totalCoches = 0;

    public Coche() {                    // constructor sin datos: marca se queda en null
        totalCoches++;                  // cada coche creado suma 1 al contador compartido
    }

    public Coche(String marca) {
        this.marca = marca;
        totalCoches++;
    }

    public void mostrarEstado() {
        System.out.println(marca + " | km: " + kilometros
                + " | arrancado: " + arrancado + " | depósito: " + deposito);
    }

    public static int getTotalCoches() {    // método estático para leer el atributo estático
        return totalCoches;
    }
}
