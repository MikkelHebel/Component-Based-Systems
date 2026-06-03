# Component Based Systems Labs

## Prerequisites

- **Java 17** or later (`java -version`)
- **Maven 3.8+** (`mvn -version`)

## Repository Structure

| Folder | Lab | Description |
|--------|-----|-------------|
| `AsteroidsFX/` | L1–L4 | Baseline game — JPMS modules, ServiceLoader, provides/uses |
| `AsteroidsServiceLocator/` | L2–L3 | Pre-JPMS version using `META-INF/services` files |
| `SplitPackageDemo/` | L5 | Split-package error demo and resolution via `ModuleLayer` |
| `AsteroidsSpring/` | L6 | Spring IoC replaces manual wiring; `@Configuration` + `opens` |
| `AsteroidsMicroService/` | L9 | Adds Spring Boot `ScoringService` REST microservice |
| `AsteroidsPortfolio/` | Portfolio | Complete submission — Map background, CheatMenu plugin, game-over |
| `CheatMenuPlugin/` | Portfolio | Standalone plugin (separate Maven project, zero build-time coupling) |
| `ServiceLoaderDictionary/` | Extra | Side demo: SPI pattern applied to dictionary lookup |

## AsteroidsPortfolio

The portfolio version of the game, built on top of AsteroidsSpring. Adds two new plugin modules:

- **Map** (`Map/`) implements the `MapService` SPI and returns a URI to a space background
  image. Core discovers it at runtime via `ServiceLoader`; removing the JAR reverts to a
  plain black background.
- **CheatMenu** (`CheatMenuPlugin/`) — a standalone Maven project with zero build-time coupling
  to AsteroidsPortfolio. The game discovers it purely at runtime via `ServiceLoader` scanning
  `plugins/`. Press **Escape** in-game to open the settings window (speed, cooldown, lives).

### Build and run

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

### Unit Tests

Nine tests across three classes (`AsteroidSplitterImpl`, `AsteroidProcessor`,
`PlayerControlSystem`) using JUnit 5 + Mockito BDD (`@Spy` + `then().should()`).
Run from the portfolio root:

```bash
cd AsteroidsPortfolio
mvn test -pl Asteroids,Player
```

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

Extends AsteroidsFX by replacing manual plugin wiring in `Core` with Spring IoC. A
`@Configuration(proxyBeanMethods = false)` class (`GameConfig`) calls `ServiceLocator`
once at startup to collect the three SPI lists (`IGamePluginService`,
`IEntityProcessingService`, `IPostEntityProcessingService`) and declares them as `@Bean`s.
Spring then injects them into `Game` via constructor injection. `App` bootstraps an
`AnnotationConfigApplicationContext` instead of calling `new Game()` directly.

`proxyBeanMethods = false` is required because Spring's default CGLIB subclassing conflicts
with JPMS strong encapsulation — `GameConfig` lives in a package that is `opens`ed to Spring
but not exported, so CGLIB cannot subclass it. With proxy methods disabled, Spring injects
already-constructed singleton beans as constructor parameters, which is fully JPMS-compatible.

- `mods-mvn/` — Core, Common, JavaFX, and all Spring JARs (module path)
- `plugins/` — all plugin JARs loaded at runtime via `ServiceLocator` and `ModuleLayer`

```bash
cd AsteroidsSpring
mvn clean install
mvn exec:exec
```

The unit tests in `Asteroids/` and `Player/` were written at this stage and are carried
forward unchanged into `AsteroidsPortfolio`. Run them from either project root:

```bash
mvn test -pl Asteroids,Player
```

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
