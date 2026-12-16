package u11_Numeros_Aleatorios;
import java.util.Random;
public class Dado {
    // static: un único Random para todos los dados. final: no se reasigna.
    private static final Random GENERADOR = new Random();

    private int caras;
    private int valor;

    public Dado() {
        this(6);                 // dado normal de 6 caras
    }

    public Dado(int caras) {
        this.caras = caras;
        this.valor = 1;
    }

    public int lanzar() {
        valor = GENERADOR.nextInt(1, caras + 1);   // 1..caras (el límite superior no entra)
        return valor;                              // lo guarda Y lo devuelve
    }

    public int getValor() {
        return valor;            // último valor, sin volver a tirar
    }
}
