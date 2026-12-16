# 03 · Métodos

## Qué son
Los **métodos** son las **acciones** que un objeto sabe hacer: el **comportamiento**. Normalmente **leen o modifican los atributos** del propio objeto.

```java
public double retirar(double cantidad) { ... }
// modificador + tipo de retorno + nombre(parámetros) { cuerpo }
```

## Partes de un método
| Parte | Ejemplo | Significado |
|---|---|---|
| Modificador | `public` | Quién puede llamarlo |
| Retorno | `boolean` / `void` | Qué devuelve (`void` = nada) |
| Nombre | `retirar` | `lowerCamelCase`, un verbo |
| Parámetros | `(double cantidad)` | Datos que recibe |
| Cuerpo | `{ ... }` | El código |

## Tipos según lo que hacen
- **Consulta (getter)**: devuelve algo, no cambia nada → `getSaldo()`.
- **Modificador (setter / acción)**: cambia el estado → `ingresar(50)`.
- **Auxiliar `private`**: solo lo usa la propia clase.
- **Estático (`static`)**: pertenece a la clase, no a un objeto → `Calculadora.euroADolar(10)`.

## Método de instancia vs estático

| | De instancia (sin `static`) | Estático (`static`) |
|---|---|---|
| Se llama con | `objeto.metodo()` | `Clase.metodo()` |
| Necesita objeto | Sí | No |
| Ve los atributos de instancia | **Sí** | **No** (ni `this`) |

Hasta la Unidad 2 todo era `static` porque trabajábamos sin objetos. **Ahora, los métodos de los objetos NO llevan `static`.**

## `return` y `void`
- `void`: hace algo pero no devuelve valor → se llama como instrucción: `c.ingresar(10);`
- Con tipo: devuelve un valor → lo puedes guardar o imprimir: `double s = c.getSaldo();`

## Sobrecarga
Mismo nombre, distintos parámetros (número o tipo). Funciona igual que con los constructores.

## Ejemplo
`Cuenta.java` reúne todos los tipos de método. Leer los comentarios de `Principal.java`.
