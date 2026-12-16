# 04 · Objetos

## Qué es
Un **objeto** es un **ejemplar concreto** (una **instancia**) de una clase. Tiene **estado** (valores reales en sus atributos) y **comportamiento** (los métodos de su clase).

## Crear un objeto: instanciar
Dos pasos, que casi siempre se escriben juntos:

```java
Persona david;                               // 1. Declarar: la variable existe, pero NO apunta a nada
david = new Persona("David", "García");      // 2. Instanciar: new crea el objeto y devuelve su referencia
```
```java
Persona david = new Persona("David", "García");   // los dos pasos en una línea
```

`new` hace tres cosas: **reserva memoria**, **ejecuta el constructor** y **devuelve la referencia** (dirección) del objeto.

## Usar un objeto: el operador punto
```java
referencia.miembro
david.saludar();            // método
david.setEdad(20);          // método con parámetro
int e = david.getEdad();    // método que devuelve
```
Solo puedes usar los miembros que el modificador de acceso permita (los `private` no).

## Muchos objetos, una sola clase
- Cada `new` crea un objeto **nuevo e independiente**, con **sus propios** valores.
- Dos objetos pueden estar **en el mismo estado** (mismos valores) y seguir siendo **dos objetos distintos**.
- Modificar uno **no afecta** al otro (salvo que sean el mismo objeto con dos nombres, ver carpeta 07).

## Clase vs objeto (el error más común)

| Clase | Objeto |
|---|---|
| `Figura` | `new Figura(3, "rojo")` |
| Se escribe una vez | Se crean cuantos hagan falta |
| No tiene valores | Tiene valores concretos |
| Existe al escribir el código | Existe al ejecutar el programa |

## Ejemplo
`Principal.java` crea varias figuras, las modifica y muestra que son independientes.
