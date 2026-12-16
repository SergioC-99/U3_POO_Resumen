# Mapa general: clase, objeto, atributo, método

Si solo te quedas con una página de toda la unidad, que sea esta.

## La analogía que lo ordena todo

| Mundo real (casas) | POO / Java | Pregunta que responde |
|---|---|---|
| El **plano** de la casa | **Clase** (`class Casa`) | ¿Cómo son *todas* las casas? |
| Una **casa construida** | **Objeto** (`new Casa(...)`) | ¿Cuál casa *en concreto*? |
| El color de las paredes, nº de ventanas | **Atributos** (`private String color;`) | ¿Qué *tiene* / qué *sabe* el objeto? |
| Abrir la puerta, encender la luz | **Métodos** (`public void abrirPuerta()`) | ¿Qué *sabe hacer* el objeto? |
| El proceso de construirla | **Constructor** (`public Casa(...)`) | ¿Cómo se deja listo un objeto nuevo? |

## Las 4 piezas, separadas

| | Clase | Objeto | Atributo | Método |
|---|---|---|---|---|
| **Qué es** | Plantilla | Ejemplar concreto (instancia) de una clase | Dato que guarda el objeto | Acción que sabe hacer el objeto |
| **Cuántas hay** | Una | Tantas como `new` hagas | Uno por cada objeto (salvo `static`) | Uno definido, usado por todos los objetos |
| **Dónde vive** | En su archivo `.java` | En memoria, al ejecutar | Dentro del objeto | Dentro de la clase |
| **Se crea con** | `public class Persona {}` | `new Persona("Ana", 20)` | `private int edad;` | `public void saludar() {}` |
| **Se usa con** | `Persona` (como tipo) | Una variable: `Persona p` | `this.edad` (dentro) | `p.saludar()` (fuera) |
| **Tiene valores** | **No** | **Sí** (su estado) | **Sí** (distinto en cada objeto) | No, tiene código |

> **Idea clave:** la clase *describe*, el objeto *existe*. Una clase sola no hace nada: hace falta un `main` que cree objetos con `new` y les envíe mensajes.

## Estado y comportamiento

- **Estado** = los valores de los atributos *en este momento*. Dos objetos distintos pueden estar en el mismo estado y seguir siendo dos objetos.
- **Comportamiento** = los métodos. Normalmente leen o cambian el estado.

## Las 5 ideas de la POO

1. **Abstracción**: quedarte solo con lo relevante *para tu problema* (diseño).
2. **Encapsulación**: atributos `private` + métodos `public` (implementación).
3. **Modularidad**: dividir el programa en clases independientes.
4. **Herencia**: *(Unidad 7)*.
5. **Polimorfismo**: *(Unidad 7)*.

## Orden de lectura recomendado

`01_Clase` → `u02_Atributos` → `u03_Metodos` → `u04_Objetos` → `u05_Constructores` → `u06_this_Getters_Setters` → `u07_Referencias` → `u08_Modificadores_Acceso` → `u09_toString` → `10_Static` → `u11_Numeros_Aleatorios` → `12_Revision_de_tus_proyectos`

## Cómo compilar y ejecutar

Cada carpeta es independiente (cada una tiene su propio `Principal.java`). Desde la carpeta:

```bash
javac *.java
java Principal
```

La carpeta `u08_Modificadores_Acceso` usa paquetes, mira su README. Para probar todas de golpe: `bash compilar_todo.sh` (necesita Java 17 o superior).

## Regla de oro de nombres

- Clases: `UpperCamelCase`, sustantivo en singular (`CuentaBancaria`).
- Atributos, métodos, variables: `lowerCamelCase` (`numLados`, `calcularArea`).
- Un archivo por clase pública, con el **mismo nombre**: `Persona.java`.
