package u07_Referencias;
public class Principal {

    // Recibe una COPIA de la flecha: modifica el objeto ORIGINAL.
    public static void pintarDeNegro(Figura f) {
        f.setColor("negro");
    }

    // Cambia solo su flecha LOCAL: el original no se entera.
    public static void reemplazar(Figura f) {
        f = new Figura(9, "gris");
    }

    public static void main(String[] args) {
        // ---- A) Dos variables, un objeto ----
        Figura a = new Figura(5, "azul");
        Figura b = a;                       // se copia la flecha, no el objeto
        b.setColor("rosa");
        System.out.println(a.getColor());   // rosa  (a y b ven el mismo objeto)

        // ---- B) == compara referencias ----
        Figura x = new Figura(3, "rojo");
        Figura y = new Figura(3, "rojo");   // otro objeto, mismos valores
        Figura z = x;
        System.out.println(x == y);         // false: dos objetos distintos
        System.out.println(x == z);         // true: el mismo objeto
        // Para comparar el CONTENIDO se comparan los atributos:
        System.out.println(x.getNumLados() == y.getNumLados()
                && x.getColor().equals(y.getColor()));   // true

        // ---- C) null ----
        Figura vacia = null;                // no apunta a nada
        if (vacia != null) {                // comprobación previa: evita la excepción
            System.out.println(vacia.getColor());
        }
        try {
            System.out.println(vacia.getColor());   // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("No hay figura: la variable vale null");
        }

        // ---- D) Objetos como parámetros ----
        Figura w = new Figura(4, "verde");
        pintarDeNegro(w);
        System.out.println(w.getColor());      // negro (se modificó el original)
        reemplazar(w);
        System.out.println(w.getNumLados());   // 4 (w sigue apuntando al mismo objeto)
    }
}
