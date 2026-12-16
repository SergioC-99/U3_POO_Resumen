# 11 · Números aleatorios

## `Math.random()`
Método estático que devuelve un `double` en **[0, 1)** (puede valer 0, nunca 1).

```java
int numero = (int) (Math.random() * 10);        // 0..9
int dado   = (int) (Math.random() * 6) + 1;     // 1..6
// Entre min y max, ambos incluidos:
// (int) (Math.random() * (max - min + 1)) + min
```
El `(int)` recorta los decimales.

## La clase `Random` (`import java.util.Random;`)
Un **objeto generador** con un método por tipo:

```java
Random r = new Random();
r.nextInt(10);       // 0..9
r.nextInt(1, 7);     // 1..6 (el segundo límite NO se incluye)
r.nextDouble();      // 0.0 a 1.0 (sin incluir 1.0)
r.nextBoolean();
```

### Semilla
`new Random(12345)`: con la **misma semilla** sale **siempre la misma secuencia**. Muy útil para **probar** un programa. Sin semilla, cada ejecución es distinta.

## El ejemplo del dado
`Dado` usa `private static final Random GENERADOR`:
- `static` → **un solo generador** compartido por todos los dados (no uno por dado).
- `final` → la referencia no se puede reasignar (constante, nombre en MAYÚSCULAS).

Observa también `this(6)`: el constructor sin parámetros delega en el de caras.

## Importante al usar un método que "tira"
Cada llamada a `lanzar()` **genera un valor nuevo**. Si llamas a `d.lanzar()` dos veces en la misma iteración (una para imprimir y otra para sumar), estás usando **dos tiradas distintas**. Guarda el resultado en una variable y úsala.

```java
int tirada = d.lanzar();      // una sola tirada
System.out.println(tirada);   // misma tirada que luego usas para sumar
```

## Ejemplo
`Dado.java` y `Principal.java` (tiradas y semillas).
