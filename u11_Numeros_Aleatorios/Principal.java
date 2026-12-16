package u11_Numeros_Aleatorios;
import java.util.Random;
public class Principal {
    public static void main(String[] args) {
        // Math.random(): double en [0,1) -> lo convertimos a un entero 1..6
        int a = (int) (Math.random() * 6) + 1;
        System.out.println("Math.random: " + a);

        // Dado: una tirada guardada en variable
        Dado d6 = new Dado();
        int tirada = d6.lanzar();
        System.out.println("tirada: " + tirada + " | getValor(): " + d6.getValor());
        // las dos cifras coinciden: getValor() no tira de nuevo

        // Misma semilla -> misma secuencia
        Random r1 = new Random(12345);
        Random r2 = new Random(12345);
        System.out.println(r1.nextInt(100) + " " + r1.nextInt(100));
        System.out.println(r2.nextInt(100) + " " + r2.nextInt(100));
        // las dos líneas salen IGUALES
    }
}
