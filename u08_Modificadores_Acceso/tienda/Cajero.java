package u08_Modificadores_Acceso.tienda;     // OTRO paquete

import u08_Modificadores_Acceso.banco.Auditor;
import u08_Modificadores_Acceso.banco.Cuenta;

public class Cajero {
    public static void main(String[] args) {
        Cuenta c = new Cuenta();

        System.out.println(c.titular);      // OK: public
        // System.out.println(c.oficina);   // ERROR: package-private, otro paquete
        // System.out.println(c.saldo);     // ERROR: private
        // c.anotarMovimiento();            // ERROR: private
        c.ingresar(50);                     // OK: public (por dentro usa lo private)
        System.out.println(c.getSaldo());   // OK: 150.0 (antes imprime "Movimiento anotado" por ingresar)

        Auditor.revisar(c);                 // OK: Auditor sí está en el paquete banco
    }
}
