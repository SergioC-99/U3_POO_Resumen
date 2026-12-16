package u06_this_Getters_Setters;
public class ContadorMal {
    private int valor;

    public void setValor(int valor) {
        valor = valor;      // ERROR LÓGICO: asigna el parámetro al parámetro.
                            // El atributo "valor" NO cambia (se queda en 0).
    }

    public int getValor() {
        return valor;       // aquí "valor" sí es el atributo (no hay parámetro)
    }
}
