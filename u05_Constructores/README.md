# 05 · Constructores

## Qué es
Un **constructor** es un bloque que se ejecuta **automáticamente al hacer `new`**. Su trabajo: dejar el objeto en un **estado inicial correcto**.

## Se distingue de un método por dos cosas
1. Se llama **exactamente igual que la clase**.
2. **No tiene tipo de retorno**, ni siquiera `void`. (Con `void` pasaría a ser un método normal que se llama como la clase.)

```java
public Persona(String nombre, int edad) { ... }   // constructor
public void Persona() { ... }                     // ¡NO es constructor, es un método!
```

## Constructor por defecto
Si **no escribes ninguno**, Java crea uno sin parámetros que no hace nada.

> **Trampa:** en cuanto escribes **un** constructor con parámetros, el de por defecto **desaparece**. `new Persona()` daría error si no lo escribes tú.

## Sobrecarga
Puedes tener varios constructores si difieren en el **número o tipo** de parámetros: `Persona()`, `Persona(String, String)`, `Persona(String, String, int)`.

## `this(...)`: un constructor llama a otro
Evita repetir código. El constructor **más completo** hace el trabajo y los demás le pasan valores por defecto.

```java
public Persona() {
    this("Sin nombre", "", 0);     // llama al constructor de 3 parámetros
}
```
**Reglas**
- `this(...)` debe ser la **primera instrucción** del constructor.
- Java elige el constructor cuyos parámetros encajen con los argumentos.

### `this` vs `this(...)`
| | Qué es | Dónde |
|---|---|---|
| `this.edad` | El atributo `edad` de **este objeto** | Cualquier método o constructor |
| `this(...)` | Llamada a **otro constructor** | Solo la 1ª línea de un constructor |

## Buena práctica
Asignar los atributos a través de los **setters** dentro del constructor completo, para que las comprobaciones estén en un solo sitio.

## Traza: en qué orden salen los mensajes
Con `this(...)` se ejecuta **primero el constructor al que se llama** y **después** el resto del que llamó. Mira `Punto.java` y compara tu predicción con la salida.

## Ejemplo
`Persona.java` (tres constructores encadenados) y `Punto.java` (traza con mensajes).
