package u03_Metodos;
public class Principal {
    public static void main(String[] args) {
        Cuenta c = new Cuenta("Marta", 100);

        c.ingresar(50);                       // void: se llama como instrucción
        System.out.println(c.getSaldo());     // 150.0  (devuelve un valor, lo imprimimos)

        boolean ok = c.retirar(500);          // devuelve boolean, lo guardamos
        System.out.println(ok);               // false (no hay saldo suficiente)
        System.out.println(c.getSaldo());     // 150.0 (no cambió)

        c.ingresar(-20);                      // cantidad no válida: el método lo ignora
        System.out.println(c.getSaldo());     // 150.0

        // c.esCantidadValida(5);             // ERROR: es private

        // Método estático: se llama con el nombre de la CLASE, sin crear objeto.
        System.out.println(Cuenta.euroADolar(10));   // 10.8
    }
}
