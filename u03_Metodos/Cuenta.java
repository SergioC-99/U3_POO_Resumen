package u03_Metodos;
public class Cuenta {
    private String titular;
    private double saldo;

    public Cuenta(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    // MÉTODO MODIFICADOR, void: cambia el estado y no devuelve nada.
    public void ingresar(double cantidad) {
        if (esCantidadValida(cantidad)) {   // llama a un método auxiliar
            saldo += cantidad;              // modifica el atributo del objeto
        }
    }

    // MÉTODO CON RETORNO: avisa con true/false de si pudo hacerlo.
    public boolean retirar(double cantidad) {
        if (esCantidadValida(cantidad) && cantidad <= saldo) {
            saldo -= cantidad;
            return true;                    // return termina el método
        }
        return false;
    }

    // MÉTODO DE CONSULTA (getter): solo devuelve, no cambia nada.
    public double getSaldo() {
        return saldo;
    }

    // MÉTODO AUXILIAR private: solo se puede usar dentro de Cuenta.
    private boolean esCantidadValida(double cantidad) {
        return cantidad > 0;
    }

    // MÉTODO ESTÁTICO: no usa ningún atributo del objeto, así que no necesita objeto.
    public static double euroADolar(double euros) {
        return euros * 1.08;
    }
}
