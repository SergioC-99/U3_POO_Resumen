# 01 · Clase

## Qué es
Una **clase** es una **plantilla** (plano, molde). Dice **qué atributos** y **qué métodos** tendrán todos los objetos de ese tipo, pero **no les da valores concretos**.

## Estructura de una clase (orden habitual)

```java
public class NombreDeLaClase {
    // 1. ATRIBUTOS      (lo que el objeto TIENE)
    // 2. CONSTRUCTORES  (cómo se CREA)
    // 3. MÉTODOS        (lo que el objeto HACE)
}
```

## Diagrama UML (para diseñar antes de programar)

```
┌───────────────────────────────┐
│ Persona                       │  <- nombre de la clase
├───────────────────────────────┤
│ - nombre : String             │  <- atributos   ( - = private )
│ - edad : int                  │
├───────────────────────────────┤
│ + Persona(nombre, edad)       │  <- constructor ( + = public )
│ + saludar() : void            │  <- métodos
└───────────────────────────────┘
```

## Convenciones
- Sustantivo **en singular**: `Persona`, no `Personas`.
- `UpperCamelCase`: `CuentaBancaria`, `NaveEspacial`.
- Una clase de primer nivel solo puede ser `public` o sin modificador (por ahora, siempre `public`).
- Archivo con el mismo nombre: `Persona.java`.

## Ejemplo
Mira `Persona.java` (la clase) y `Principal.java` (quien la usa). Fíjate en que **en `Persona.java` no hay ninguna persona real**: solo la descripción.

## Errores típicos
- Pensar que declarar la clase ya crea algo. No: hasta que no haces `new`, no existe ningún objeto.
- Nombre del archivo distinto del de la clase pública → error de compilación.
