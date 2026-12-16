# 10 · Atributos y métodos estáticos

`static` = pertenece a la **clase**, no a cada objeto.

## Atributo estático
Una **única copia** compartida por todos los objetos (aunque no haya ninguno).

| | De instancia | Estático |
|---|---|---|
| Pertenece a | Cada objeto | La clase |
| Copias | Una por objeto | Una sola |
| Acceso | `objeto.atributo` | `Clase.atributo` |
| Se inicializa | Cada vez que se crea un objeto | Una vez, al cargar la clase |

Uso típico: **contadores**, constantes (`static final`), un generador compartido.

## Método estático
Se llama con el **nombre de la clase**, sin crear objeto. Para operaciones que **no dependen del estado de un objeto**: cálculos, utilidades, leer un atributo estático.

```java
double area = Calculadora.areaRectangulo(5, 6);
```

### Límite fundamental
Un método estático **no puede usar atributos de instancia ni `this`** (no se ejecuta sobre ningún objeto, no sabría de cuál). El error:

```
non-static variable numLados cannot be referenced from a static context
```
(Es el mismo que cuando llamabas desde `main` a un método sin `static`.)

## Cómo saber que algo es estático
Se usa con el nombre de la clase delante: `Math.random()`, `Integer.parseInt(...)`, `Calculadora.euroADolar(...)`.

## Contar objetos con `this(...)`
Si tus constructores se llaman entre sí con `this(...)`, **incrementa el contador solo en el constructor que de verdad crea el objeto** (el más completo). Si lo haces en todos, un solo objeto contaría varias veces.

## Ejemplo
`Alumno.java` (contador estático, `this(...)` y método estático), `Calculadora.java` (clase de utilidades) y `Principal.java`.
