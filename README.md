# Laboratorio: instanciación de objetos, referencias y enumeraciones

En este laboratorio completas las clases de una pequeña flota de autos de alquiler: dos enumeraciones
(`TipoCombustible` y `EstadoAuto`), la clase `Auto`, una clase con operaciones que reciben autos como
parámetros (`ServicioAutos`) y un puesto de estacionamiento (`PuestoEstacionamiento`) que guarda la
referencia a un auto o `null`.

## Objetivos

- Completar enumeraciones con atributos, constructor y métodos.
- Escribir una clase con atributos `private`, un constructor que valida y métodos que cambian su estado.
- Distinguir el mismo objeto (`==`) de otro objeto con los mismos datos (`equals` en la placa).
- Recibir y devolver referencias en los métodos, y manejar `null` sin que el programa se detenga.
- Guardar y soltar referencias (`null`) para que los objetos que ya no se usan queden libres.

## Qué contiene el proyecto

```text
objects-lab/
├── README.md     este enunciado
├── pom.xml       configuración de Maven
└── src/
    ├── main/java/programming/objectslab/TipoCombustible.java        enum de combustibles (parte A)
    ├── main/java/programming/objectslab/EstadoAuto.java             enum de estados (parte A)
    ├── main/java/programming/objectslab/Auto.java                   el auto (partes A y B)
    ├── main/java/programming/objectslab/ServicioAutos.java          operaciones con autos (parte B)
    ├── main/java/programming/objectslab/PuestoEstacionamiento.java  puesto de estacionamiento (parte C)
    ├── main/java/programming/objectslab/AutosApp.java               programa que usa las clases (ya está hecho)
    └── test/java/programming/objectslab/LaboratorioObjetosTest.java pruebas visibles
```

Modificas `TipoCombustible`, `EstadoAuto`, `Auto`, `ServicioAutos` y `PuestoEstacionamiento`. No cambies las
pruebas ni los nombres, los parámetros o el tipo de retorno de los métodos públicos, ni las constantes de
los enums: el docente califica con estas pruebas y con otras adicionales.

## Cómo trabajar

1. Abre el proyecto desde el `pom.xml` y ejecuta las pruebas (`mvn test`): al inicio fallan todas.
2. Declara primero los atributos de cada clase (tabla de abajo); luego completa el constructor.
3. Completa los métodos parte por parte y ejecuta las pruebas después de cada uno.
4. Antes de programar un método que recibe una referencia, piensa qué pasa si llega `null`.
5. Al final, ejecuta `AutosApp` y compara su salida con la de la sección "Salida de AutosApp".

## Los atributos que declaras

| Clase | Atributos `private` |
|---|---|
| `TipoCombustible` | `final String etiqueta` |
| `EstadoAuto` | `final String etiqueta` |
| `Auto` | `String placa`, `String marca`, `int kilometraje`, `TipoCombustible tipoCombustible`, `EstadoAuto estado` |
| `PuestoEstacionamiento` | `String codigo`, `Auto auto` (`null` si el puesto está libre) |

## Los métodos

### Parte A ★: enumeraciones y la clase Auto

| Método | Qué hace | Ejemplo |
|---|---|---|
| `TipoCombustible.getEtiqueta()` | el nombre para mostrar | `DIESEL` → `"Diésel"` |
| `TipoCombustible.usaCombustible()` | `true` para todos menos `ELECTRICO` | `HIBRIDO` → `true` |
| `EstadoAuto.getEtiqueta()` | el nombre para mostrar | `EN_MANTENIMIENTO` → `"En mantenimiento"` |
| `EstadoAuto.puedeAlquilarse()` | `true` solo para `DISPONIBLE` | `ALQUILADO` → `false` |
| `Auto(placa, marca, tipoCombustible, kilometraje)` | crea un auto `DISPONIBLE`; valida los datos (ver abajo) | `new Auto(null, "Kia", null, -5)` → `SIN-PLACA`, `GASOLINA`, 0 km |
| getters | `getPlaca`, `getMarca`, `getKilometraje`, `getTipoCombustible`, `getEstado` | |
| `alquilar()` | si se puede alquilar, pasa a `ALQUILADO` y devuelve `true` | dos veces seguidas → `true`, `false` |
| `devolver(kilometros)` | si está alquilado y los km no son negativos, suma los km, pasa a `DISPONIBLE` y devuelve `true` | 15000 km + 250 → 15250 |
| `enviarAMantenimiento()` | de `DISPONIBLE` a `EN_MANTENIMIENTO` | alquilado → `false` |
| `terminarMantenimiento()` | de `EN_MANTENIMIENTO` a `DISPONIBLE` | disponible → `false` |
| `describir()` | placa · marca · combustible · km · estado | `"PBA-1234 · Toyota · Gasolina · 15000 km · Disponible"` |

Validación del constructor: si la placa o la marca llegan `null` o vacías (`""`), se guardan las constantes
`PLACA_DESCONOCIDA` (`"SIN-PLACA"`) o `MARCA_DESCONOCIDA` (`"Sin marca"`); si el combustible llega `null`, se
guarda `GASOLINA`; si el kilometraje es negativo, 0. El estado inicial siempre es `DISPONIBLE`.

### Parte B ★★: métodos que reciben y devuelven referencias

| Método | Qué hace | Ejemplo |
|---|---|---|
| `auto.esMismoAuto(otro)` | `true` si `otro` es el mismo objeto | con un alias → `true`; con otro objeto de los mismos datos → `false` |
| `auto.tieneMismaPlaca(otro)` | `true` si `otro` tiene la misma placa (con `equals`) | dos objetos `PBA-1234` → `true` |
| `auto.elegirMenosUsado(otro)` | devuelve la referencia al auto con menos km (`this` si empatan o si `otro` es `null`) | Toyota 15000 km y BYD 3000 km → el BYD |
| `ServicioAutos.registrarViaje(auto, kilometros)` | alquila y devuelve el auto con esos km; cambia el objeto de quien llama | `registrarViaje(alias, 120)` → el auto original queda con 120 km más |
| `ServicioAutos.comparar(primero, segundo)` | `"Falta un auto"`, `"Mismo auto"`, `"Misma placa"` o `"Autos distintos"` | `comparar(auto, null)` → `"Falta un auto"` |

Ningún método de la parte B lanza `NullPointerException`: con `null` devuelven `false`, `this` o un texto.
`registrarViaje` devuelve `false` sin cambiar nada si el auto es `null`, si los km son negativos o si el
auto no se puede alquilar.

### Parte C ★★★: un puesto que guarda una referencia o null

| Método | Qué hace | Ejemplo |
|---|---|---|
| `PuestoEstacionamiento(codigo)` | crea un puesto libre | `new PuestoEstacionamiento("P-01")` |
| `getCodigo()`, `getAuto()` | el código y el auto (o `null`) | puesto libre → `getAuto()` es `null` |
| `estaLibre()` | `true` si no hay auto | |
| `estacionar(auto)` | estaciona si el puesto está libre, `auto` no es `null` y el auto no está `ALQUILADO` | en un puesto ocupado → `false` |
| `sacar()` | devuelve el auto y deja el puesto libre (`null`); si estaba libre, devuelve `null` | |
| `moverA(otro)` | pasa el auto a `otro` si este tiene auto y `otro` no es `null`, no es este mismo puesto y está libre | |
| `describir()` | `"P-01: libre"` o `"P-01: PBA-1234 (Toyota)"` | |

## Salida de AutosApp

Con todo completo, `AutosApp` muestra:

```text
PBA-1234 · Toyota · Gasolina · 15000 km · Disponible
Mismo auto
Misma placa
Falta un auto
Kilometraje del sedán: 15120
Menos usado: PCD-5678
P-01: libre
P-02: PCD-5678 (BYD)
P-02: libre
Salió: PCD-5678 · BYD · Eléctrico · 3000 km · Disponible
PBA-1234 · Toyota · Gasolina · 15120 km · Disponible
```

Lee sus comentarios: dicen qué objetos quedan elegibles para el recolector de basura y por qué.

## Pistas

- En los enums, el constructor solo guarda el dato: `this.etiqueta = etiqueta;`.
- `puedeAlquilarse()` y `usaCombustible()` comparan la constante con `==`: `return this == DISPONIBLE;`.
- Placa vacía o `null`: `placa == null || placa.equals("")`. El orden importa: si `placa` es `null`, `||` ya
  no evalúa `placa.equals("")` y no hay `NullPointerException`.
- `esMismoAuto` compara referencias (`==`); `tieneMismaPlaca` compara el contenido de las placas (`equals`).
- Dentro de `Auto` puedes leer los atributos de `otro` (`otro.kilometraje`): es de la misma clase.
- `elegirMenosUsado` no crea autos: devuelve `this` u `otro`.
- `registrarViaje` puede usar `alquilar()` y `devolver(...)` del auto que recibe; revisa antes los casos en
  que no debe cambiar nada (si alquila y luego no puede devolver, el auto se queda alquilado).
- `comparar` puede usar `esMismoAuto` y `tieneMismaPlaca`; el orden de las preguntas importa.
- `sacar()`: guarda la referencia en una variable local, pon el atributo en `null` y devuelve la variable.
- `moverA`: después de las validaciones, `otro.auto = sacar();` (también puedes leer `otro.auto`: es de la misma clase).

## Entrega

Entrega el proyecto completo, sin la carpeta `target/`, según indique tu docente. Antes de entregar,
comprueba que el proyecto compila y ejecuta `mvn test`.
