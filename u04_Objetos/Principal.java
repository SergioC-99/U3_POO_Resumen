package u04_Objetos;
public class Principal {
    public static void main(String[] args) {
        // DECLARAR e INSTANCIAR en dos pasos
        Figura f1;                         // f1 existe pero no apunta a ningún objeto (aún)
        f1 = new Figura(3, "amarillo");    // ahora apunta a un objeto nuevo

        // En una sola línea:
        Figura f2 = new Figura(3, "amarillo");   // mismo ESTADO que f1, pero OTRO objeto
        Figura f3 = new Figura(4, "verde");

        // USAR objetos con el operador punto
        System.out.println(f1.getColor());       // amarillo
        System.out.println(f3.getNumLados());    // 4

        // Los objetos son independientes: cambiar f1 no toca a f2.
        f1.setColor("rojo");
        System.out.println(f1.getColor());       // rojo
        System.out.println(f2.getColor());       // amarillo  <- no cambió

        // Un objeto le pide datos a otro y se los pasa a un tercero:
        f3.setColor(f2.getColor());              // f3 ahora es "amarillo"
        System.out.println(f3.getColor());       // amarillo

        // Tres variables -> tres objetos distintos -> una sola clase (Figura).
    }
}
