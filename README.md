# Heirloom

**A turn-based roguelike written in plain Java 21 to show clean object-oriented design.**

![Heirloom gameplay](docs/gameplay.gif)

Your family's heirloom lies at the bottom of an old crypt. Descend five randomly generated
floors, fight rats, bats, skeletons, orcs and wraiths, grow stronger with every victory and
defeat the Crypt Keeper to claim what is yours.

Fittingly for a game about an inheritance, the code is a showcase of object-oriented
programming: abstraction, encapsulation, inheritance, polymorphism, generics and design
patterns, in about 2,000 lines of Java with no runtime dependencies.

## Highlights

- **Procedural dungeons**: rooms joined by corridors, different in every game and reproducible
  from a seed.
- **Field of view and fog of war**: you only see what is in your line of sight, and explored
  areas are remembered.
- **Turn-based combat** with experience levels, health regeneration and a final boss.
- **Monsters with different minds**: some chase you, others flutter around erratically.
- **Potions, scrolls and equipment**: better weapons and armor are worn automatically.
- **Pixel art drawn in code**: every sprite is an 8 × 8 grid of characters; there are no image
  files.
- **Strict MVC**: the model does not import a single Swing class, so the 41 unit tests play
  whole games without opening a window.

## How to play

You need Java 21 or later and Maven.

```bash
mvn package
java -jar target/heirloom.jar
```

| Key             | Action                                             |
|-----------------|----------------------------------------------------|
| Arrows / WASD   | Move. Walk into a monster to attack it.            |
| 1 – 9           | Use an item of the inventory.                      |
| Space           | Wait a turn. Resting slowly restores your health.  |
| Enter or `>`    | Take the stairs down.                              |
| R               | Play again once the game is over.                  |

![A fight on the third floor](docs/screenshot.png)

## Design

### Model, view and controller

```mermaid
flowchart LR
    Player((Player)) -- presses keys --> Controller[KeyboardController]
    Controller -- commands --> Model[Game]
    Model -- notifies --> View[GameWindow]
    View -- reads --> Model
```

The **controller** turns key presses into commands such as `moveHero(Direction.EAST)`. The
**model** plays the turn and notifies its observers, and the **view** repaints itself by reading
the model. The model never knows how it is displayed.

### One turn

Both the hero and the monsters express their decisions as `Action` objects, and the game checks
and performs all of them in the same way.

```mermaid
sequenceDiagram
    participant Controller as KeyboardController
    participant Game
    participant Action
    participant Monster
    participant View as GameWindow
    Controller->>Game: moveHero(EAST)
    Game->>Action: isPossible(world)
    Game->>Action: perform(world)
    loop every monster
        Game->>Monster: nextAction(world)
        Monster-->>Game: action chosen by its Behavior
        Game->>Action: perform(world)
    end
    Game->>View: update()
```

### Main classes of the model

```mermaid
classDiagram
    class Game {
        +moveHero(Direction)
        +rest()
        +useItem(int)
        +descendStairs()
        +restart()
    }
    class World {
        <<interface>>
        +hero() Hero
        +isFree(Position) boolean
        +log(String)
    }
    class Creature {
        <<abstract>>
        +takeDamage(int, World)
        +moveTo(Position, World)
        #inspectFloor(World)
        #die(World)*
    }
    class Item {
        <<abstract>>
        +offerTo(Hero, World)*
    }
    class Consumable {
        <<abstract>>
        +use(Hero, World)*
    }
    class Action {
        <<interface>>
        +isPossible(World) boolean
        +perform(World)
    }
    class Behavior {
        <<interface>>
        +nextAction(Monster, World) Action
    }
    class MonsterType {
        <<enumeration>>
    }
    Game ..|> World
    Game --> Level
    Game --> Hero
    Level --> "*" Monster
    Level --> "*" Item
    Creature <|-- Hero
    Creature <|-- Monster
    Monster <|-- Boss
    Monster --> MonsterType
    MonsterType --> Behavior
    Hero *-- Inventory
    Inventory o-- "*" Consumable
    Item <|-- Consumable
    Item <|-- Equipment
    Consumable <|-- HealingPotion
    Consumable <|-- LightningScroll
    Consumable <|-- TeleportScroll
    Action <|.. MoveAction
    Action <|.. AttackAction
    Action <|.. WaitAction
    Action <|.. UseItemAction
    Behavior <|.. ChaseBehavior
    Behavior <|.. WanderBehavior
    Behavior <|.. ErraticBehavior
    ErraticBehavior o-- Behavior : decorates
```

## Object-oriented concepts

| Concept | Where to look |
|---|---|
| **Abstraction** | Abstract classes `Creature`, `Item`, `Consumable` and `GamePanel`; interfaces `Action`, `Behavior`, `World` and `GameObserver`. |
| **Encapsulation** | Every field is private and there are no setters. Lists are handed out read-only, and `World` exposes only what actions, items and creatures need. |
| **Inheritance** | `Creature` → `Hero`, `Monster` → `Boss`; `Item` → `Consumable` → `HealingPotion`, `LightningScroll`, `TeleportScroll`; `Item` → `Equipment`; `GamePanel` → `MapPanel`, `SidePanel`, `LogPanel`. |
| **Polymorphism** | `Item.offerTo` (consumables go to the inventory, equipment is worn if it is better), `Consumable.use`, `Creature.die` (the hero's death loses the game, the boss's wins it), `Action.perform` and `Behavior.nextAction`. The production code has no `instanceof`. |
| **Composition over inheritance** | Monsters take their statistics and behavior from their `MonsterType` instead of needing one subclass each; the hero *has* an `Inventory`; `GameWindow` *has* a `JFrame` instead of being one. |
| **Generics** | `Grid<T>`, `WeightedTable<T>` and the bounded method `<E extends Enum<E>> spawnTable(...)`, which builds the spawn tables of both monsters and items. |
| **Modern Java** | Records (`Position`, `Stats`, `Room`, `Rarity`), enums with data (`MonsterType`, `ItemType`), exhaustive `switch` expressions, method references as factories (`HealingPotion::new`). |

## Design patterns

| Pattern | Where | Why |
|---|---|---|
| Model-View-Controller | `model`, `view` and `controller` packages | The rules of the game do not depend on Swing. |
| Observer | `GameObserver`, `GameWindow` | The view repaints itself whenever the model changes. |
| Command | `Action` and its implementations | Player and monster turns are performed alike. |
| Strategy | `Behavior`, `ChaseBehavior`, `WanderBehavior` | Each type of monster plugs in its own mind. |
| Decorator | `ErraticBehavior` | Adds randomness to any behavior without touching it. |
| Template method | `Creature.takeDamage` → `die`, `Creature.moveTo` → `inspectFloor`, `GamePanel.paintComponent` → `drawContents` | A common flow with steps that subclasses fill in. |
| Factory method | `ItemType.newItem()`, `LevelGenerator.newLevel(depth)` | Builds the right subclass, or a whole level, from a description. |
| Facade | `Game` | A single entry point for the controller and the view. |
| Dependency injection | `Game(Random, IntFunction<Level>)` | Tests play on hand-made levels with a fixed seed. |

## Code style

The code follows the coding and design guide of my *Programming Technology* course:

- Expressive identifiers without abbreviations. Methods that return a boolean are phrased as
  questions (`isAlive()`, `canCarryMore()`), and those that return a value are named after it
  (`health()`, `nextAction()`), so there are no `get` prefixes.
- No magic numbers: every arbitrary value is a named constant or a row of a documented table.
- Methods of at most 20 lines and 4 parameters, classes under 400 lines, one statement
  per line and braces always.
- A header comment in every file, class and method.
- Polymorphism instead of type checks, composition before inheritance, and getters only where
  the design needs them.

## Tests

```bash
mvn test
```

The tests build tiny levels out of text, which keeps them short and readable:

```java
Game game = AsciiLevels.game("#@r#");    // wall, hero, rat, wall
game.moveHero(Direction.EAST);           // walking into the rat attacks it
```

They cover movement, combat, experience, items, monster behavior, the field of view and the
level generator, which is checked over many seeds to make sure that every room is reachable.

## Project structure

```
src/main/java/com/miguellozano/heirloom
├── Main.java          connects the model, the view and the controller
├── controller/        key presses → game commands
├── model/             the game itself, free of Swing
│   ├── Game.java      turn sequence and observers
│   ├── World.java     what actions, items and creatures may see and change
│   ├── action/        Move, Attack, Wait, UseItem
│   ├── behavior/      monster minds
│   ├── creature/      Creature → Hero, Monster → Boss
│   ├── dungeon/       levels, generator, field of view
│   ├── geometry/      Position, Direction, Line, Grid<T>
│   └── item/          Item → Consumable, Equipment
└── view/              Swing panels and pixel art
```

## Play it in a web page

The same jar runs in the browser with [CheerpJ](https://cheerpj.com/), a Java virtual machine
in WebAssembly. The page in [`web/index.html`](web/index.html) does it:

```bash
mvn package
cp target/heirloom.jar web/
npx http-server web -p 8080
```

Then open `http://localhost:8080`. The server must support range requests, which Python's
`http.server` does not. CheerpJ's free Community licence asks for a "Built with CheerpJ" credit
and for CheerpJ to be loaded from its CDN, and the page does both.

## Ideas for the future

- Ranged monsters and spells.
- Saving and loading games.
- Checking the style guide automatically with Checkstyle in the CI build.

## Author

**Miguel Lozano Pinilla**, computer engineering student. Released under the [MIT licence](LICENSE).
