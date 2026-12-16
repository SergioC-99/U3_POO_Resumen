# 08 · Modificadores de acceso

Deciden **desde dónde** se puede usar cada miembro (atributo, constructor, método). Dentro de su **propia clase**, todo es siempre accesible.

| Modificador | Misma clase | Mismo paquete | Subclase otro paquete | Resto |
|---|---|---|---|---|
| `public` | Sí | Sí | Sí | Sí |
| `protected` | Sí | Sí | Sí (Unidad 7) | No |
| *(sin modificador)* = package-private | Sí | Sí | No | No |
| `private` | Sí | No | No | No |

- **`public`**: accesible desde cualquier sitio.
- **`private`**: solo dentro de la clase. **Lo usaremos para los atributos.**
- **package-private** (no escribir nada): solo clases del mismo paquete. Suele ser un **olvido**: escribe siempre el modificador.
- **`protected`**: como package-private + subclases. Se deja para la Unidad 7.

Las clases de primer nivel solo pueden ser `public` o package-private. Los miembros admiten los cuatro.

## Regla práctica de la unidad
- Atributos → `private`.
- Constructores y métodos que se usan desde fuera → `public`.
- Métodos auxiliares → `private`.

## Paquetes
Agrupan clases (módulos). El paquete se declara en la **primera línea**: `package banco;` y el archivo vive en una carpeta con ese nombre. Para usar una clase de otro paquete: `import banco.Cuenta;`.

## Ejemplo
```
banco/Cuenta.java      (paquete banco)
banco/Auditor.java     (paquete banco, mismo que Cuenta)
tienda/Cajero.java     (paquete tienda, OTRO paquete)
```
`Auditor` y `Cajero` intentan acceder a miembros de `Cuenta`. En `Cajero` hay líneas comentadas que **no compilan**: descoméntalas una a una y lee el error.

## Compilar y ejecutar (desde esta carpeta)
```bash
javac -d out banco/*.java tienda/*.java
java -cp out tienda.Cajero
```
