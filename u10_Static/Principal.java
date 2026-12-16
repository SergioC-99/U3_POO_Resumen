package u10_Static;
public class Principal {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("Lucía");
        Alumno a2 = new Alumno();
        Alumno a3 = new Alumno("Pablo");

        System.out.println(a1.getNumero());          // 1   (dato de instancia)
        System.out.println(a3.getNumero());          // 3
        System.out.println(Alumno.getTotalAlumnos()); // 3  (dato de la clase)

        // Métodos estáticos: sin crear objetos de Calculadora.
        System.out.println(Calculadora.areaRectangulo(5, 6));   // 30.0
        System.out.println(Calculadora.cuadrado(7));            // 49
    }
}
