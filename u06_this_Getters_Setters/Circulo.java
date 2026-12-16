package u06_this_Getters_Setters;
public class Circulo {
    private double radio;           // private: nadie puede escribir c.radio = -5

    public Circulo(double radio) {
        setRadio(radio);            // pasa por el setter -> se aplica la comprobación
    }

    public double getRadio() {
        return radio;               // getter: solo lee
    }

    public void setRadio(double radio) {
        if (radio < 0) {            // la clase decide qué valores son válidos
            radio = 0;
        }
        this.radio = radio;
    }

    public double calcularArea() {  // método que usa el atributo (no necesita parámetros)
        return Math.PI * radio * radio;
    }
}
