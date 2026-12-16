# 06 · `this`, getters, setters y encapsulación

## Encapsulación
Agrupar atributos y métodos en la clase y **ocultar el interior**: desde fuera solo se usa lo que la clase decide mostrar.

**Por qué:**
- Nadie deja el objeto en un **estado imposible** (edad negativa, saldo inventado).
- Puedes **cambiar el interior** sin romper el código que usa la clase.

**Cómo en Java:** atributos `private` + métodos `public` (getters/setters) que controlan el acceso.

```java
c.radio = -5;      // ERROR de compilación (radio es private)
c.setRadio(-5);    // permitido, pero el setter lo corrige a 0
```

## Getters y setters

| | Getter | Setter |
|---|---|---|
| Nombre | `get` + Atributo (`getEdad`). Si es `boolean`: `is` (`isEnMision`) | `set` + Atributo (`setEdad`) |
| Parámetros | Ninguno | El nuevo valor |
| Devuelve | El valor | `void` |
| Sirve para | Leer | Cambiar, **con comprobaciones** |

No todos los atributos necesitan setter: si un dato no debe cambiar (nº de cuenta), **no escribas su setter**.

### ¿Por qué no `public int valor;`?
- Atributo `public`: cualquiera pone cualquier valor. Si mañana no puede ser negativo, hay que revisar **todo** el programa.
- Con setter: añades la comprobación **en un único sitio**.

## La palabra `this`
`this` = **este objeto** (el que está ejecutando el método).

### El problema: el parámetro oculta al atributo
```java
public void setEdad(int edad) {
    edad = edad;        // ¡asigna el parámetro a sí mismo! El atributo no cambia.
}
```
Dentro del método, `edad` siempre es el parámetro (el más cercano). IntelliJ lo avisa en gris: *Variable is assigned to itself*.

### Solución
```java
public void setEdad(int edad) {
    this.edad = edad;   // this.edad = atributo ; edad = parámetro
}
```
(Otra opción es llamar distinto al parámetro, `edadNueva`, pero lo habitual es usar `this`.)

## Ejemplo
- `ContadorMal.java` → el error `valor = valor`.
- `ContadorBien.java` → con `this`.
- `Circulo.java` → encapsulación con validación.
- `Principal.java` → comparación de resultados.

## Atajo de IntelliJ
`Alt + Insert` genera constructores/getters/setters, pero **sin comprobaciones** y en el examen escrito lo harás a mano: aprende a escribirlos tú primero.
