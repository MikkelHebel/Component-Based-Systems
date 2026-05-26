# Component-Based Systems Labs

## Prerequisites

- **Java 17** or later (`java -version`)
- **Maven 3.8+** (`mvn -version`)

## Repository Structure

| Folder | Lab | Description |
|--------|-----|-------------|
| `AsteroidsFX/` | L1–L4 | Baseline game — JPMS modules, ServiceLoader, provides/uses |
| `AsteroidsServiceLocator/` | L2–L3 | Pre-JPMS version using `META-INF/services` files |
| `SplitPackageDemo/` | L5 | Split-package error demo and resolution via `ModuleLayer` |
| `AsteroidsSpring/` | L6 | Spring IoC replaces ServiceLoader; `@Autowired` + `opens` |
| `AsteroidsMicroService/` | L9 | Adds Spring Boot `ScoringService` REST microservice |
| `AsteroidsPortfolio/` | Portfolio | Complete submission — Map background, CheatMenu plugin, game-over |
| `CheatMenuPlugin/` | Portfolio | Standalone plugin (separate Maven project, zero build-time coupling) |
| `ServiceLoaderDictionary/` | Extra | Side demo: SPI pattern applied to dictionary lookup |

## AsteroidsPortfolio

The portfolio version of the game, built on top of AsteroidsMicroService. Adds two new plugin modules:

- **Map** (`Map/`) implements the `MapService` SPI, returns a space background image.
Core discovers it at runtime via `ServiceLoader` removing the JAR reverts to a
plain black background.
- **CheatMenu** (`CheatMenuPlugin/`) a **standalone project** with no build time coupling
  to AsteroidsPortfolio. Demonstrates that a truly external plugin can be dropped in without
  touching the main project at all. Press **Escape** ingame to pause and open the settings
  window (player speed, enemy speed, shoot cooldown, lives).

### Design decision: CheatMenuPlugin as a standalone project

`CheatMenuPlugin` lives outside the AsteroidsPortfolio Maven multi-module build. This is
intentional, By keeping CheatMenuPlugin separate AsteroidsPortfolio has zero knowledge of it at any stage.
The game discovers it purely at runtime via `ServiceLoader` from the `plugins/` directory.

### Build and run

Start the scoring service first:

```bash
cd AsteroidsMicroService/ScoringService
mvn spring-boot:run
```

Build and run the game:

```bash
cd AsteroidsPortfolio
mvn clean install
mvn exec:exec
```

To enable the cheat menu, build the standalone plugin (requires AsteroidsPortfolio to be
installed first so `Common` is in the local Maven repo):

```bash
cd CheatMenuPlugin
mvn install
```

This copies `CheatMenuPlugin-1.0-SNAPSHOT.jar` into `AsteroidsPortfolio/plugins/`. The next
`mvn exec:exec` will pick it up. Delete the JAR to disable it.

## AsteroidsServiceLocator

The same Asteroids game using the pre-JPMS SPI pattern. No `module-info.java` anywhere.
Services are registered via `META-INF/services/<interface-fqcn>` text files bundled inside each plugin JAR, and
discovered by `ServiceLoader.load(service)` scanning the thread context classloader across the full
classpath. The `ServiceLocator` class is a thin cache wrapper with no `ModuleLayer` logic.

- `libs/` — all game JARs (Core, Common, plugins) on the classpath
- `javafx-mods/` — JavaFX JARs on the module path (JavaFX is distributed as named modules regardless)

```bash
cd AsteroidsServiceLocator
mvn clean install
mvn exec:exec
```

## AsteroidsFX

A component-based Asteroids game using JPMS and ServiceLoader with a ModuleLayer.

- `mods-mvn/` — Core, Common, JavaFX (module path)
- `plugins/` — all plugin JARs loaded at runtime via `ServiceLocator` and `ModuleLayer`

```bash
cd AsteroidsFX
mvn clean install
mvn exec:exec
```

## AsteroidsSpring

The same Asteroids game with Spring IoC added to `Core`. JPMS still handles plugin discovery via `ServiceLocator` and `ModuleLayer` Spring takes over dependency injection — `GameConfig` calls `ServiceLocator` once at startup and wires the three plugin lists into `Game` via constructor injection. `App` bootstraps an `AnnotationConfigApplicationContext` instead of calling `new Game()` directly.

- `mods-mvn/` — Core, Common, JavaFX, and all Spring JARs (module path)
- `plugins/` — all plugin JARs loaded at runtime via `ServiceLocator` and `ModuleLayer`

```bash
cd AsteroidsSpring
mvn clean install
mvn exec:exec
```

### Unit Tests (AsteroidsSpring)

Tests are written against `AsteroidsSpring` rather than `AsteroidsFX` because `AsteroidsSpring` is the
final version of the game. The component logic being tested (splitting, movement, input handling) is
identical between both projects only the wiring in `Core` changed when Spring was introduced.

Run all tests from the `AsteroidsSpring` root:

```bash
cd AsteroidsSpring
mvn test -pl Asteroids,Player
```

#### AsteroidSplitterImpl (`Asteroids` module)

Tests use JUnit 5 with Mockito BDD-style verification (`@Spy` + `then().should()`).

| Test | What it verifies |
|---|---|
| `asteroidSplits_intoTwoEntities` | Radius 16 produces exactly two child entities |
| `asteroidDoesNotSplit_belowMinRadius` | Radius 14 (half = 7) produces no children |
| `splitAsteroids_haveHalfRadius` | Each child carries exactly half the parent radius (8.0) |

#### AsteroidProcessor (`Asteroids` module)

| Test | What it verifies |
|---|---|
| `asteroidMoves_inDirectionOfRotation` | Rotation 0 increases x by 80 per second, y unchanged |
| `asteroid_wrapsAroundRightEdge` | x=790 wraps to 70 after one tick on an 800-wide screen |
| `nonAsteroidEntities_areNotMoved` | Non-ASTEROID types are skipped entirely |

#### PlayerControlSystem (`Player` module)

| Test | What it verifies |
|---|---|
| `playerRotatesLeft_whenLeftKeyHeld` | LEFT key decreases rotation by 5 degrees per tick |
| `playerMovesForward_whenUpKeyHeld` | UP key with rotation 0 increases x by 200 per second |
| `playerDoesNotMove_withNoKeysHeld` | Position and rotation are unchanged when no keys are held |

## AsteroidsMicroService

Extends `AsteroidsSpring` with a separate scoring microservice. `ScoringService` is a standalone
Spring Boot REST API that tracks the running score in memory. `CollisionDetector` reports destroyed
asteroids (+10 pts) and destroyed enemies (+25 pts) to it via `java.net.http.HttpClient` (fire-and-forget
so the game loop never blocks). The game runs normally if the service is not reachable.

Start the scoring service first, then run the game:

```bash
cd AsteroidsMicroService/ScoringService
mvn spring-boot:run
```

```bash
cd AsteroidsMicroService
mvn clean install
mvn exec:exec
```

Query the current score at any time:

```bash
curl http://localhost:8080/score
```

### Scoring Service Endpoints

| Method | Path | Description |
|---|---|---|
| `GET` | `/score` | Returns `{"score": N}` |
| `POST` | `/score/add?points=N` | Adds N to the score, returns new total |

## ServiceLoaderDictionary

Demonstrates the ServiceLoader pattern with multiple providers (pre-JPMS, META-INF/services).

```bash
cd ServiceLoaderDictionary
mvn package
mvn exec:java -pl DictionaryApp
```

## SplitPackageDemo

Demonstrates the JPMS split package problem and how `ModuleLayer` resolves it.

`GreeterEN` and `GreeterDA` both declare package `dk.sdu.cbse.greeting`. Both live in `plugins/`
Step 1 tries to load them into the same `ModuleLayer` and catches the `LayerInstantiationException`.
Step 2 loads each into its own child layer, showing both providers work without conflict.

- `mods/` — GreeterAPI only (the SPI contract)
- `plugins/` — GreeterEN and GreeterDA (the conflicting implementations)

```bash
cd SplitPackageDemo
mvn install
cd App
java --module-path=mods:target/App-1.0-SNAPSHOT.jar --module=App/dk.sdu.cbse.demo.Main
```
