# 02 · Atributos

## Qué son
Los **atributos** son los **datos** de un objeto: su **estado**. Son como variables que **pertenecen al objeto** y se pueden usar desde cualquier método de la clase.

```java
private String marca;   // modificador + tipo + nombre (lowerCamelCase)
```

## Tipos de atributo

| | De instancia | Estático (`static`) |
|---|---|---|
| Pertenece a | Cada objeto | La clase |
| Copias | Una por objeto | Una sola, compartida |
| Acceso | `objeto.atributo` / `this.atributo` | `Clase.atributo` |
| Ejemplo | `edad`, `color` | `numFiguras` (contador) |

## Valores por defecto (¡solo atributos!)

Si no inicializas un atributo, Java le da un valor:

| Tipo | Por defecto |
|---|---|
| `int`, `double`… | `0` / `0.0` |
| `boolean` | `false` |
| `char` | `'\u0000'` |
| Objetos (`String`…) | `null` |

> **Variables locales NO**: una variable declarada dentro de un método y sin inicializar da error de compilación (`variable might not have been initialized`).

## Inicializar
- En la declaración, si es un valor simple: `private double deposito = 50.0;`
- En el constructor, si hay lógica (comprobaciones, bucles).

## Buena práctica
Los atributos van **`private`** (encapsulación). Se leen/modifican con getters y setters (carpeta 06).

## Ejemplo
`Coche.java` tiene atributos de instancia (con y sin valor inicial) y uno estático. `Principal.java` muestra los valores por defecto.
