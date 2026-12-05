# Examen Ordinario POO — "Crónicas de Ébano"

## Sección I (Análisis) y Sección II (Diseño UML)

> Volver al [README](../README.md)

---

## Sección I. Análisis

### a) Clasificación de términos

| Término | Clase / Atributo / Método | Justificación (si es ambiguo) |
|---|---|---|
| Jugador | Ninguno | Es la persona dueña de la cuenta que crea y controla al Personaje. Es externo al sistema, por eso no se modela: dentro del juego, quien tiene nombre, vida y ataca es el Personaje. |
| Nombre | Atributo | Es el nombre de cada Personaje, Enemigo, Objeto o Equipo que se crea (ej. "cad1to"). Es atributo en varias clases. |
| Daño | Atributo, Método | Es atributo y método. Como método, `recibirDano()` hace que un personaje o enemigo pierda vida. Como atributo, es el daño base de las Armas y el daño causado que se guarda en cada registro del historial (a enemigos o personajes). |
| Equipo | Clase | |
| Poción | Clase | |
| Mazmorra | Clase | |
| Fuerza | Atributo | |
| Historial | Atributo | Es atributo de Mazmorra: una lista donde se guarda quién atacó, a quién atacó y cuánto daño causó. Cada elemento de la lista es una clase propia: `RegistroCombate`. |
| Enemigo | Clase | |
| Capacidad | Atributo | |

### b) Jerarquía entre Personaje y Enemigo

**Lo que comparten Personaje y Enemigo:** vida actual, vida máxima, nivel, nombre, atacar, recibir daño.
**Lo que solo tiene Personaje:** inventario, equipo.

| Pregunta | Respuesta |
|---|---|
| ¿Un Orco es un Personaje? ¿Por qué? | No. Si heredara de Personaje tendría inventario y podría entrar a un equipo, y el enunciado dice que los enemigos no tienen ninguna de las dos cosas. |
| ¿Propones una jerarquía? ¿Cómo quedaría? | `Entidad` es la clase padre de todas. Sus hijas son `Personaje` (con `Guerrero`, `Mago` y `Arquero`) y `Enemigo` (con `Orco` y `Dragon`). En mi modelo, Entidad es todo ser que tiene vida y combate; los objetos no son entidades porque no tienen vida ni atacan. |
| Criterio de herencia | Relación "es-un": un Orco no ES UN Personaje porque no tiene inventario ni pertenece a un equipo. Pero un Orco y un Guerrero SÍ SON entidades, porque los dos tienen nombre, nivel, vida actual y vida máxima, y pueden `recibirDano()` y `atacar()`. |
| ¿Qué clases serían abstractas? | `Entidad`, `Personaje` y `Enemigo`: no existe una entidad, un personaje o un enemigo genérico, siempre es un subtipo concreto (Guerrero, Orco, etc.). |
| ¿Qué métodos serían abstractos? | `calcularAtaque()`, porque cada subtipo calcula su ataque de forma distinta. `recibirDano()` y `atacar()` son iguales para todos, así que se escriben una sola vez en Entidad. En Personaje también `getTipoArma()` y `getPosicion()`, porque cada subtipo usa un tipo de arma y una posición distintos (ver inciso c). |
| ¿Por qué clase abstracta y no interfaz? | Elegí clase abstracta porque Entidad tiene atributos (nombre, nivel, vida actual y vida máxima) que una interfaz no puede guardar. Así `recibirDano()` se escribe una sola vez en Entidad en lugar de repetirlo en cada clase. |

### c) Ambigüedades

**1. "Eliminado definitivamente"**

- *¿Por qué es ambigua?* No queda claro si con vida 0 el personaje ya está eliminado para siempre o si se podría revivir con alguna poción u objeto.
- *Mi interpretación:* Vida 0 = eliminado definitivamente. Cuando un Personaje muere su inventario deja de existir y ningún objeto lo puede revivir.
- *Cómo afecta mi diseño:* Después de cada ataque, la Mazmorra revisa qué personajes murieron (`estaVivo()`). A cada uno le pide que suelte sus objetos: el personaje vacía su inventario, lo elimina y se los entrega, y la Mazmorra los pasa a la lista del suelo. Una poción no cura a un personaje con vida 0.

**2. "Caen al suelo del mapa"**

- *¿Por qué es ambigua?* El enunciado nunca define un mapa: se puede interpretar como una clase propia que guarde los objetos de los que mueren, o simplemente como un lugar del sistema donde se puedan consultar.
- *Mi interpretación:* El "mapa" es la propia mazmorra: el suelo es una lista donde se guardan los objetos de los personajes que murieron, y se pueden consultar con `mostrarObjetosSuelo()`.
- *Cómo afecta mi diseño:* Mazmorra tiene un atributo `List<Objeto> objetosEnSuelo` y el método `mostrarObjetosSuelo()`. Es agregación: los objetos siguen existiendo aunque el inventario donde estaban se haya destruido.

**3. El combate: en qué orden y a quién se ataca**

- *¿Por qué es ambigua?* No dice en qué orden atacan, a quién ataca cada uno, ni si todos atacan a un solo objetivo o a varios.
- *Mi interpretación:* El combate es por oleadas: en cada oleada salen hasta 3 orcos y la oleada final es el Dragón, que es el jefe. En cada ronda atacan primero los personajes vivos, uno por uno, al primer enemigo vivo de la oleada; después cada orco vivo ataca a un solo personaje. Los orcos atacan primero a quien está al frente (el Guerrero); solo si muere atacan a los de atrás (Mago y Arquero). Si hay más de uno al frente, atacan al primero y, cuando muere, pasan al siguiente. La oleada sigue hasta que mueren todos sus enemigos y entonces sale la siguiente. El Dragón, en cambio, lanza un ataque que golpea a todos los personajes vivos.
- *Cómo afecta mi diseño:* La lógica vive en Mazmorra (`ejecutarRonda()`), no en el Main: la Mazmorra recibe la lista de enemigos en orden, forma oleadas de hasta 3 y deja al jefe (el último de la lista) solo en la oleada final. El Main solo decide cuándo se juega cada ronda y puede usar una poción entre rondas. Para elegir objetivo, cada subtipo de Personaje responde su posición (enum `Posicion`: FRENTE para el Guerrero, ATRAS para Mago y Arquero), así la Mazmorra busca primero al primer personaje vivo del frente y, si no hay, al primero de atrás, sin `instanceof`. Para saber quién ataca a todos se usa polimorfismo (cada enemigo responde si su ataque es en área con `atacaEnArea()`). Cada golpe se guarda como un `RegistroCombate` separado, uno por personaje golpeado.

**4. Armas: "con daño base"**

- *¿Por qué es ambigua?* No dice si cualquier personaje puede usar cualquier arma, ni cómo se suma el daño del arma al ataque.
- *Mi interpretación:* Cualquier personaje puede equipar cualquier arma que lleve en su inventario. Si el tipo de arma corresponde a su clase (Guerrero–espada, Mago–bastón, Arquero–arco) suma el daño base completo; si no, solo suma el 25 %. No tendría sentido que un arquero haga el mismo daño con un bastón que con un arco. Si el ataque base es 0 (Mago sin maná o Arquero sin flechas), el arma no suma nada.
- *Cómo afecta mi diseño:* Arma tiene un atributo `tipo` (enum `TipoArma`: ESPADA, BASTON, ARCO) y cada subtipo de Personaje responde cuál es su tipo de arma (método abstracto en Personaje), así se comparan sin `instanceof`. El daño del arma entra como bonus con el método sobrecargado `atacar(objetivo, bonus)`, así las fórmulas de R1 no cambian. Esta regla se documenta en el README.

---

## Sección II. Diseño UML (clases)

![Diagrama de clases](diagrama_clases_cronicas_de_ebano.png)

Fuente del diagrama: [`diagrama_clases_cronicas_de_ebano.mmd`](diagrama_clases_cronicas_de_ebano.mmd) (Mermaid).

### Paquete `entidades`

**Entidad** — abstracta

- Atributos: `- nombre : String`, `- vidaActual : int`, `- vidaMaxima : int`, `- nivel : int`
- Métodos: `# Entidad(nombre, vidaMaxima, nivel)`, `+ calcularAtaque() : int {abstracto}`, `+ atacar(objetivo : Entidad) : int`, `+ atacar(objetivo : Entidad, bonus : int) : int «sobrecarga»`, `+ recibirDano(cantidad : int) : void` (la vida no baja de 0), `+ curar(cantidad : int) : void` (no pasa de vidaMaxima; no cura si vida = 0), `+ estaVivo() : boolean`, `+ getNombre()`, `+ getVidaActual()`, `+ getVidaMaxima()`, `+ getNivel()`, `+ toString()`
- Relaciones: Herencia — Personaje y Enemigo heredan de Entidad.

**Personaje** — abstracta

- Atributos: `- inventario : Inventario`, `- equipo : Equipo`, `- armaEquipada : Arma`
- Métodos: `# Personaje(nombre, vidaMaxima, nivel, capacidadInventario)` (crea su inventario), `+ getTipoArma() : TipoArma {abstracto}`, `+ getPosicion() : Posicion {abstracto}`, `+ atacar(objetivo : Entidad) : int` (sobrescribe: suma el bonus del arma), `+ recoger(objeto)`, `+ usarObjeto(objeto)`, `+ consumir(objeto)`, `+ equiparArma(arma)`, `+ soltarObjetos() : List<Objeto>` (vacía y elimina su inventario), `+ tieneInventario() : boolean`, `+ getObjetos() : List<Objeto>`, `+ getPesoCargado() : int`, `+ getArmaEquipada() : Arma`, `+ getEquipo() / setEquipo(equipo)`, `- verificarInventario()`
- Relaciones: Herencia — hereda de Entidad; Guerrero, Mago y Arquero heredan de Personaje. Composición — Personaje 1 ◆— 0..1 Inventario (0 cuando ya fue eliminado). Asociación — Personaje 0..1 — 0..1 Arma (armaEquipada). Dependencia — usa TipoArma y Posicion.

**Guerrero**

- Atributos: `- fuerza : int`
- Métodos: `+ Guerrero(nombre, vidaMaxima, nivel, capacidadInventario, fuerza)`, `+ calcularAtaque() : int` → fuerza + 2 × nivel; `+ getTipoArma()` → ESPADA; `+ getPosicion()` → FRENTE; `+ getFuerza()`

**Mago**

- Atributos: `- poderMagico : int`, `- mana : int`, `+ COSTO_HECHIZO : int = 10 {static}`
- Métodos: `+ Mago(nombre, vidaMaxima, nivel, capacidadInventario, poderMagico, mana)`, `+ calcularAtaque() : int` → 2 × poderMagico + nivel; gasta 10 de maná; sin maná = 0; `+ getTipoArma()` → BASTON; `+ getPosicion()` → ATRAS; `+ getMana()`

**Arquero**

- Atributos: `- punteria : int`, `- flechas : int`
- Métodos: `+ Arquero(nombre, vidaMaxima, nivel, capacidadInventario, punteria, flechas)`, `+ calcularAtaque() : int` → punteria + nivel; gasta 1 flecha; sin flechas = 0; `+ getTipoArma()` → ARCO; `+ getPosicion()` → ATRAS; `+ getFlechas()`

**Enemigo** — abstracta

- No agrega atributos (no tiene inventario ni equipo).
- Métodos: `# Enemigo(nombre, vidaMaxima, nivel)`, `+ atacaEnArea() : boolean` → false por defecto
- Relaciones: Herencia — hereda de Entidad; Orco y Dragon heredan de Enemigo.

**Orco**

- Atributos: `- FUERZA_BRUTA : int = 8 {static}`
- Métodos: `+ Orco(nombre, vidaMaxima, nivel)`, `+ calcularAtaque() : int` → 8 + 2 × nivel

**Dragon**

- Atributos: `- ALIENTO_FUEGO : int = 15 {static}`
- Métodos: `+ Dragon(nombre, vidaMaxima, nivel)`, `+ calcularAtaque() : int` → 15 + 3 × nivel (siempre más que el Orco); `+ atacaEnArea() : boolean` → true (sobrescribe)

**Posicion** — «enumeration»: FRENTE, ATRAS. La usan Personaje (`getPosicion()`) y Mazmorra para elegir objetivo.

### Paquete `objetos`

**Objeto** — abstracta

- Atributos: `- nombre : String`, `- peso : int`
- Métodos: `# Objeto(nombre, peso)`, `+ usar(personaje : Personaje) : void {abstracto}`, `+ getNombre()`, `+ getPeso()`, `+ toString()`
- Relaciones: Herencia — Arma y Pocion heredan de Objeto.

**Arma**

- Atributos: `- danoBase : int`, `- tipo : TipoArma`
- Métodos: `+ Arma(nombre, peso, danoBase, tipo)`, `+ usar(personaje)` → lo equipa (no se consume); `+ calcularBonus(personaje) : int` → danoBase si el tipo coincide con `personaje.getTipoArma()`; si no, 25 %; `+ getDanoBase()`, `+ getTipo()`, `+ toString()`
- Relaciones: Asociación — Arma → 1 TipoArma.

**Pocion**

- Atributos: `- vidaRestaurada : int`
- Métodos: `+ Pocion(nombre, peso, vidaRestaurada)`, `+ usar(personaje)` → cura y se consume (sale del inventario); `+ getVidaRestaurada()`, `+ toString()`

**Inventario**

- Atributos: `- capacidadMaxima : int`, `- objetos : List<Objeto>`
- Métodos: `+ Inventario(capacidadMaxima)`, `+ agregar(objeto)` (lanza `CapacidadExcedidaException` si no cabe), `+ quitar(objeto) : boolean`, `+ contiene(objeto) : boolean`, `+ getPesoActual() : int`, `+ listar() : List<Objeto>` (solo lectura), `+ vaciar() : List<Objeto>`, `+ getCapacidadMaxima()`
- Relaciones: Agregación — Inventario 1 ◇— 0..\* Objeto.

**TipoArma** — «enumeration»: ESPADA, BASTON, ARCO. La usan Arma (atributo `tipo`) y Personaje (`getTipoArma()`).

**CapacidadExcedidaException** — excepción propia no verificada (extiende `RuntimeException`), con un mensaje que dice qué objeto no cupo y cuánta capacidad queda.

### Paquete `juego`

**Equipo**

- Atributos: `- nombre : String`, `- miembros : List<Personaje>`, `- disuelto : boolean`, `+ MAX_MIEMBROS : int = 3 {static}`
- Métodos: `+ Equipo(nombre)`, `+ agregar(personaje)` (si estaba en otro equipo lo deja; lanza `EquipoLlenoException` si ya hay 3), `+ quitar(personaje)`, `+ disolver()` (los personajes quedan sin equipo, no se eliminan), `+ getMiembros()`, `+ getMiembrosVivos()`, `+ estaDisuelto() : boolean`, `+ getNombre()`
- Relaciones: Agregación — Equipo 0..1 ◇— 0..3 Personaje (el personaje también conoce su equipo).

**Mazmorra**

- Atributos: `- nombre : String`, `- equipo : Equipo`, `- participantes : List<Personaje>`, `- enemigos : List<Enemigo>`, `- oleadaActual : List<Enemigo>`, `- historial : List<RegistroCombate>`, `- objetosEnSuelo : List<Objeto>`, `- rondaActual : int`, `- terminada : boolean`, `+ TAMANO_OLEADA : int = 3 {static}`
- Métodos: `+ Mazmorra(nombre, equipo, enemigos)`, `+ ejecutarRonda() : boolean` (devuelve si sigue en curso), `+ estaTerminada()`, `+ getHistorial()` (solo lectura), `+ mostrarObjetosSuelo()`, `+ getOleadaActual()`, `+ equipoGano()`, `+ getRondaActual()`, `+ getNombre()`, `- siguienteOleada()` (hasta 3 enemigos; el jefe sale solo al final), `- elegirObjetivo() : Personaje` (primero FRENTE, luego ATRAS), `- registrarAtaque(atacante, objetivo)` (si un personaje muere, recoge sus objetos), `- terminar()` (disuelve el equipo), `- primerEnemigoVivo() : Enemigo`
- Relaciones: Asociación — Mazmorra 0..1 → 1 Equipo. Agregación — Mazmorra 1 ◇— 1..\* Enemigo. Composición — Mazmorra 1 ◆— 0..\* RegistroCombate. Agregación — Mazmorra 1 ◇— 0..\* Objeto (suelo).

**RegistroCombate** — inmutable («final»)

- Atributos (todos `final`): `- ronda : int`, `- atacante : String`, `- objetivo : String`, `- dano : int`
- Métodos: `+ RegistroCombate(ronda, atacante, objetivo, dano)`, getters, `toString()`; sin setters.
- Relaciones: Composición — es parte de Mazmorra.

**EquipoLlenoException** — excepción propia no verificada (extiende `RuntimeException`), con un mensaje que dice qué personaje no pudo entrar.

### Justificaciones

| Pregunta | Respuesta |
|---|---|
| ¿Agregación o composición entre Inventario y Objeto? | Agregación. El inventario guarda objetos, pero los objetos existen por sí mismos: cuando el personaje muere y su inventario se destruye, los objetos no desaparecen, caen al suelo de la mazmorra. Si fuera composición, se destruirían junto con el inventario. |
| ¿Qué relación hay entre Personaje e Inventario? | Composición. El Personaje crea su propio inventario en su constructor (no lo recibe de fuera) y el inventario no tiene sentido sin su dueño: cuando el personaje muere, su inventario deja de existir. |
| ¿Qué método sobrecargaste? | `atacar()`. `atacar(objetivo)` es el ataque normal; `atacar(objetivo, bonus)` suma un daño extra, como el del arma equipada (completo si el tipo de arma coincide con la clase, 25 % si no). Mismo nombre, distinta lista de parámetros. Se señala con una nota en el diagrama y en el Javadoc. |
| ¿Qué paquetes usaste? | `entidades`: Entidad, Personaje, Guerrero, Mago, Arquero, Enemigo, Orco, Dragon y Posicion (los que pelean). `objetos`: Objeto, Arma, Pocion, Inventario, TipoArma y CapacidadExcedidaException (lo que se carga y se usa). `juego`: Equipo, Mazmorra, RegistroCombate y EquipoLlenoException (cómo se agrupan y cómo se combate); ahí también está la clase `Main` de demostración. Cada paquete junta clases que trabajan juntas. |
