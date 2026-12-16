package u08_Modificadores_Acceso.banco;

public class Cuenta {
    public String titular = "Marta";    // public: accesible desde cualquier sitio
    String oficina = "Centro";          // package-private (sin modificador): solo paquete banco
    private double saldo = 100;         // private: solo dentro de Cuenta

    public double getSaldo() {          // public: la forma permitida de ver el saldo
        return saldo;
    }

    private void anotarMovimiento() {   // private: método auxiliar interno
        System.out.println("Movimiento anotado");
    }

    public void ingresar(double cantidad) {
        saldo += cantidad;              // dentro de la clase SÍ se puede tocar saldo
        anotarMovimiento();             // y llamar a sus métodos private
    }
}
