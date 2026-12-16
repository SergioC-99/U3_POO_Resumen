# 07 · Referencias (la clave de la unidad)

## La idea
- Una variable **primitiva** (`int`, `double`, `boolean`…) guarda **el valor**.
- Una variable de **objeto** guarda una **referencia** (una flecha, la dirección en memoria), **no el objeto**.

```
int a = 5;                       a  [ 5 ]
Figura f = new Figura(3,"rojo"); f  [ ●──]───▶ [ Figura | numLados=3 | color="rojo" ]
```

## Dos variables, un objeto
Asignar una variable de objeto a otra **copia la flecha, no el objeto**:

```java
Figura f1 = new Figura(3, "rojo");
Figura f2 = f1;            // f2 apunta al MISMO objeto
f2.setColor("azul");
f1.getColor();             // "azul"  <- f1 también lo ve
```

## `==` vs `equals()`
| | Qué compara |
|---|---|
| `==` | Las **referencias**: `true` solo si es **el mismo objeto** |
| `equals()` | El **contenido** (en `String` ya está hecho) |

Dos objetos distintos con los mismos valores **no** son `==`. Por eso los `String` se comparan con `.equals()`. Para comparar figuras, compara sus atributos uno a uno. (Escribir tu propio `equals` es en la Unidad 7.)

## `null` y `NullPointerException`
- `null` = la variable **no apunta a ningún objeto**.
- Enviar un mensaje a `null` (`p.getEdad()`) lanza **`NullPointerException`**: no hay nadie que responda.
- Cómo se evita: **comprobar antes** (`if (p != null)`) o **crear el objeto** que faltaba. También se puede capturar con `try/catch`.
- Lee el mensaje de la excepción: te dice qué variable era `null`.

## Objetos sin referencias
Si ninguna variable apunta a un objeto, ya no se puede usar: el **recolector de basura** libera su memoria solo.

```java
Figura f = new Figura(3, "rojo");
f = new Figura(4, "verde");     // la figura roja se queda sin referencias
```

## Objetos como parámetros
El parámetro recibe **una copia de la referencia**. Consecuencias:
- El método **sí puede modificar** el objeto original (la flecha apunta al mismo).
- Si el método hace que su parámetro apunte a **otro objeto**, la variable original **no se entera**.

## Ejemplo
`Principal.java` recorre todos estos casos. Predice cada salida en papel antes de ejecutar.
