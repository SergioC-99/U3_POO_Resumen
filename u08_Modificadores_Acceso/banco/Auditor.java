package u08_Modificadores_Acceso.banco;     // MISMO paquete que Cuenta

public class Auditor {
    public static void revisar(Cuenta c) {
        System.out.println(c.titular);      // OK: public
        System.out.println(c.oficina);      // OK: mismo paquete (package-private)
        // System.out.println(c.saldo);     // ERROR: saldo es private (ni en el mismo paquete)
        System.out.println(c.getSaldo());   // OK: por el getter
    }
}
