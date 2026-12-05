<div align="center">

#  Crónicas de Ébano

**Videojuego de rol por consola modelado con Programación Orientada a Objetos**

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![Pruebas](https://img.shields.io/badge/pruebas-17-blue?style=for-the-badge)

*Examen Ordinario · EE Diseño y Programación Orientada a Objetos*
*Universidad Veracruzana, campus Coatzacoalcos · Licenciatura en Ingeniería de Software*

</div>

---

## Contenido

- [Descripción](#-descripción)
- [Cómo ejecutarlo](#-cómo-ejecutarlo)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Diagrama de clases](#-diagrama-de-clases)
- [Conceptos de POO aplicados](#-conceptos-de-poo-aplicados)
- [Fórmulas de ataque](#-fórmulas-de-ataque)
- [Reglas propias del diseño](#-reglas-propias-del-diseño)
- [Requerimientos cubiertos](#-requerimientos-cubiertos)
- [Pruebas unitarias](#-pruebas-unitarias)
- [Ejemplo de ejecución](#-ejemplo-de-ejecución)
- [Análisis y diseño (Secciones I y II)](#-análisis-y-diseño-secciones-i-y-ii)
- [Autor](#-autor)

---

##  Descripción

En **Crónicas de Ébano** cada jugador controla un personaje (**Guerrero**, **Mago** o **Arquero**).
Los personajes cargan un **inventario** con armas y pociones, forman **equipos** de hasta tres
miembros y entran a una **mazmorra** donde combaten por rondas contra **orcos** y un **dragón**.
Cada ataque queda guardado en un **historial de combates**.

Cuando un personaje llega a 0 de vida queda eliminado: su inventario deja de existir y sus
objetos caen al suelo de la mazmorra. Al terminar, el equipo se disuelve, pero los
personajes sobrevivientes siguen existiendo.

---

##  Cómo ejecutarlo

**Requisitos:** Java 17 o superior y Maven 3.9 o superior.

```bash
# Ejecutar la demostración (clase juego.Main)
mvn compile exec:java

# Ejecutar las pruebas unitarias
mvn test
```

> 💡 En IntelliJ IDEA: **File → Open** → seleccionar la carpeta del proyecto (se detecta como
> proyecto Maven). Después, clic derecho en `Main.java` → **Run 'Main.main()'**.

---

##  Estructura del proyecto

```text
cronicas-de-ebano/
├── pom.xml
├── README.md
├── docs/
│   ├── analisis-y-diseno.md                  # Secciones I y II del examen
│   ├── diagrama_clases_cronicas_de_ebano.mmd # Diagrama en Mermaid
│   └── diagrama_clases_cronicas_de_ebano.png
└── src/
    ├── main/java/
    │   ├── entidades/   # Entidad, Personaje, Guerrero, Mago, Arquero,
    │   │                # Enemigo, Orco, Dragon, Posicion
    │   ├── objetos/     # Objeto, Arma, Pocion, Inventario, TipoArma,
    │   │                # CapacidadExcedidaException
    │   └── juego/       # Equipo, Mazmorra, RegistroCombate,
    │                    # EquipoLlenoException, Main
    └── test/java/
        ├── entidades/EntidadesTest.java
        ├── objetos/ObjetosTest.java
        └── juego/JuegoTest.java
```

| Paquete | Responsabilidad |
|---|---|
| `entidades` | Todo lo que tiene vida y combate |
| `objetos` | Lo que se carga en el inventario y se usa |
| `juego` | Cómo se agrupan los personajes y cómo se combate |

---

##  Diagrama de clases

![Diagrama de clases de Crónicas de Ébano](docs/diagrama_clases_cronicas_de_ebano.png)

El código fuente del diagrama está en [`docs/diagrama_clases_cronicas_de_ebano.mmd`](docs/diagrama_clases_cronicas_de_ebano.mmd).

---

##  Conceptos de POO aplicados

| Concepto | Dónde se aplica |
|---|---|
| **Clases abstractas** | `Entidad`, `Personaje`, `Enemigo` y `Objeto` |
| **Métodos abstractos** | `calcularAtaque()`, `getTipoArma()`, `getPosicion()` y `usar(Personaje)` |
| **Herencia** | `Entidad` → `Personaje` / `Enemigo` → `Guerrero`, `Mago`, `Arquero`, `Orco`, `Dragon` · `Objeto` → `Arma`, `Pocion` |
| **Polimorfismo** | `atacar(Entidad)` funciona igual de personaje a enemigo y de enemigo a personaje, sin `instanceof` ni casting |
| **Sobrecarga** | `atacar(Entidad)` y `atacar(Entidad, int bonus)` en `Entidad` |
| **Sobrescritura** | `Personaje.atacar(Entidad)` agrega el bonus del arma · `Dragon.atacaEnArea()` |
| **Composición** | `Personaje` ◆ `Inventario` · `Mazmorra` ◆ `RegistroCombate` |
| **Agregación** | `Inventario` ◇ `Objeto` · `Equipo` ◇ `Personaje` · `Mazmorra` ◇ `Enemigo` y `Objeto` (suelo) |
| **Asociación** | `Mazmorra` → `Equipo` · `Personaje` → `Arma` · `Arma` → `TipoArma` |
| **Encapsulamiento** | Atributos privados y listas devueltas como solo lectura |
| **Inmutabilidad** | `RegistroCombate`: clase `final`, atributos `final`, sin setters |
| **Excepciones propias** | `CapacidadExcedidaException` y `EquipoLlenoException` |

---

##  Fórmulas de ataque

| Tipo | Fórmula | Condición |
|---|---|---|
|  Guerrero | `fuerza + 2 × nivel` | — |
|  Mago | `2 × poderMagico + nivel` | Gasta 10 de maná. Sin maná suficiente: **0** |
|  Arquero | `punteria + nivel` | Gasta 1 flecha. Sin flechas: **0** |
|  Orco | `8 + 2 × nivel` | Ataca a un solo personaje |
|  Dragón | `15 + 3 × nivel` | Ataca a **todos** los personajes vivos |

---

##  Reglas propias del diseño

- **Armas:** cualquier personaje puede equipar cualquier arma que lleve en su inventario.
  Si el tipo coincide con su clase (Guerrero–ESPADA, Mago–BASTON, Arquero–ARCO) suma el daño
  base completo; si no, solo el **25 %**. Si el ataque base es 0, el arma no suma nada.
- **Pociones:** curan sin pasar de la vida máxima, salen del inventario al usarse y no reviven
  a un personaje con vida 0.
- **Eliminación:** con vida 0 el personaje queda fuera definitivamente. La mazmorra le pide
  `soltarObjetos()`: su inventario se destruye y los objetos pasan al suelo.
- **Combate por oleadas:** salen oleadas de hasta 3 enemigos y el jefe (el último de la lista)
  sale solo al final. En cada ronda atacan primero los personajes y después los enemigos.
- **Objetivo de los enemigos:** primero el personaje vivo del **FRENTE** (Guerrero) y, si no
  hay, el primero de **ATRÁS** (Mago, Arquero).
- **Fin de la mazmorra:** termina cuando muere todo el equipo o todos los enemigos; al terminar
  disuelve el equipo sin eliminar a los personajes.

---

##  Requerimientos cubiertos

| Req. | Descripción | Dónde |
|---|---|---|
| R1 | Personajes y enemigos con herencia y polimorfismo | `entidades/*` |
| R2 | Objetos e inventario con capacidad de peso | `objetos/*` |
| R3 | Eliminación de un personaje y objetos en el suelo | `Personaje.soltarObjetos()`, `Mazmorra.mostrarObjetosSuelo()` |
| R4 | Equipos de máximo 3 y cambio de equipo | `juego/Equipo.java` |
| R5 | Mazmorra por rondas con historial inmutable | `juego/Mazmorra.java`, `juego/RegistroCombate.java` |
| R6 | Método sobrecargado indicado en Javadoc | `Entidad.atacar(...)` |
| R7 | Clase principal de demostración | `juego/Main.java` |
| R8 | Pruebas unitarias con JUnit 5 | `src/test/java/*` |

---

##  Pruebas unitarias

| Clase de prueba | Qué comprueba |
|---|---|
| `EntidadesTest` | Ataque del Guerrero · Mago con y sin maná · Arquero con y sin flechas · el Dragón supera al Orco · la vida no baja de 0 · ataque polimórfico personaje ↔ enemigo · bonus del arma según su tipo |
| `ObjetosTest` | La poción no excede la vida máxima y se consume · el inventario rechaza el exceso de peso · agregar, quitar, peso y lista de solo lectura · al morir se sueltan los objetos |
| `JuegoTest` | El equipo rechaza al cuarto miembro · cambio de equipo · disolver conserva a los personajes · la mazmorra registra atacante, objetivo y daño · los objetos del eliminado caen al suelo · los orcos atacan primero al frente |

---

##  Ejemplo de ejecución

```text
===== 1. Creación de personajes e inventarios =====
Thoren (vida 120/120, nivel 5) | lleva [Espada de hierro (ESPADA, daño 8, peso 10), Poción mayor (+40 vida, peso 2)] | peso 12
Ilsa (vida 60/60, nivel 4) | lleva [Poción menor (+20 vida, peso 2)] | peso 2
Kael (vida 80/80, nivel 4) | lleva [Arco largo (ARCO, daño 6, peso 6)] | peso 6

Intentando que Ilsa cargue un hacha muy pesada...
  Excepción capturada: No cabe "Hacha de batalla" (peso 12): el inventario lleva 2 de 10 de capacidad.
```

<details>
<summary><b>Ver el combate completo</b></summary>

```text
===== 2. Equipo y mazmorra =====
Equipo Guardianes de Ébano: Thoren, Ilsa, Kael
Intentando agregar un cuarto personaje...
  Excepción capturada: El equipo Guardianes de Ébano ya tiene 3 miembros: no se puede agregar a Bruma.
Mazmorra "Cripta de Ébano" creada con Orco Gruñón, Orco Rabioso, Vharax el Dragón

===== 3. Combate =====

-- Ronda 1 | oleada: Orco Gruñón, Orco Rabioso --
  Ronda 1: Thoren atacó a Orco Gruñón y causó 33 de daño
  Ronda 1: Ilsa atacó a Orco Gruñón y causó 28 de daño
  Ronda 1: Kael atacó a Orco Gruñón y causó 24 de daño
  Ronda 1: Orco Rabioso atacó a Thoren y causó 12 de daño

-- Ronda 2 | oleada: Orco Gruñón, Orco Rabioso --
  Ronda 2: Thoren atacó a Orco Rabioso y causó 33 de daño
  Ronda 2: Ilsa atacó a Orco Rabioso y causó 28 de daño

-- Ronda 3 | oleada: Vharax el Dragón --
  Ronda 3: Vharax el Dragón atacó a Thoren y causó 33 de daño
  Ronda 3: Vharax el Dragón atacó a Ilsa y causó 33 de daño
  Ronda 3: Vharax el Dragón atacó a Kael y causó 33 de daño
  ...

-- Ronda 4 | oleada: Vharax el Dragón --
  ...
  *** Eliminación: Ilsa llegó a 0 de vida. ¿Tiene inventario? false
  *** Objetos en el suelo: [Poción menor (+20 vida, peso 2)]
  >> Thoren bebe la Poción mayor: vida 42 -> 82. ¿Sigue en su inventario? false

===== 4. Fin de la mazmorra =====
¡El equipo venció al jefe!
¿Equipo disuelto? true | miembros: 0
Los sobrevivientes siguen existiendo y forman el equipo Sobrevivientes: Thoren, Kael

===== 5. Historial completo de combates =====
  ...
Total de ataques registrados: 20
```

</details>

---

##  Análisis y diseño (Secciones I y II)

Las respuestas de la **Sección I** (clasificación de términos, jerarquía y ambigüedades) y de la
**Sección II** (diseño UML clase por clase y justificaciones) están en
[`docs/analisis-y-diseno.md`](docs/analisis-y-diseno.md).

---

##  Autor

**Diego** — Ingeniería de Software, Universidad Veracruzana (campus Coatzacoalcos)
Matrícula: `S25018129`
