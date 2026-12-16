package u06_this_Getters_Setters;
public class Principal {
    public static void main(String[] args) {
        ContadorMal malo = new ContadorMal();
        malo.setValor(30);
        System.out.println(malo.getValor());    // 0   <- el setter no hizo nada útil

        ContadorBien bueno = new ContadorBien();
        bueno.setValor(30);
        System.out.println(bueno.getValor());   // 30

        Circulo c = new Circulo(-5);            // el constructor usa setRadio -> 0
        System.out.println(c.getRadio());       // 0.0
        c.setRadio(2);
        System.out.println(c.calcularArea());   // 12.566370614359172

        // c.radio = -5;   // NO compila: radio es private
    }
}
