# 09 · El método `toString()`

## Qué es
Todos los objetos tienen un `toString()` que devuelve un `String` con información del objeto, **aunque no lo escribas** (lo heredan, Unidad 7). Pero el de por defecto es inútil:

```
Libro@6193b845      <- NombreClase @ número hexadecimal (hashcode)
```

## Sobrescribirlo
Escribe el tuyo para mostrar el **estado** del objeto. `@Override` avisa al compilador de que sobrescribes un método existente (si te equivocas en el nombre, da error).

```java
@Override
public String toString() {
    return "Libro{titulo='" + titulo + "', paginas=" + paginas + "}";
}
```

## Se llama solo
`println` y la concatenación con `+` llaman a `toString()` automáticamente. Estas tres líneas imprimen lo mismo:

```java
System.out.println(l.toString());
System.out.println(l);
System.out.println("" + l);
```

## Regla de oro
> **`toString()` devuelve, no imprime.** Dentro **no** va ningún `System.out.println`: el método construye el texto y lo devuelve; quien lo llama decide qué hacer con él.

## Ejemplo
`LibroSinToString.java` (salida inútil), `Libro.java` (con `toString`) y `Principal.java`.
