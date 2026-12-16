package u02_Atributos;
public class Principal {
    public static void main(String[] args) {
        Coche c1 = new Coche("Seat");
        Coche c2 = new Coche();            // marca sin dar -> null

        c1.mostrarEstado();   // Seat | km: 0 | arrancado: false | depósito: 50.0
        c2.mostrarEstado();   // null | km: 0 | arrancado: false | depósito: 50.0
        //  ^ cada objeto tiene SU copia de los atributos (por defecto: 0, false, null)

        // El atributo estático se pide a la CLASE, no al objeto:
        System.out.println(Coche.getTotalCoches());   // 2

        // Esto NO compilaría: una variable local no tiene valor por defecto.
        // int x;
        // System.out.println(x);   // error: variable might not have been initialized
    }
}
