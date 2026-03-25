# Component-Based Systems Labs

## AsteroidsFX

A component-based Asteroids game using JPMS and ServiceLoader with a ModuleLayer.

- `mods-mvn/` — Core, Common, JavaFX (module path)
- `plugins/` — all plugin JARs loaded at runtime via `ServiceLocator` and `ModuleLayer`

```bash
mvn clean install
mvn exec:exec
```

## AsteroidsSpring

The same Asteroids game with Spring IoC added to `Core`. JPMS still handles plugin discovery via `ServiceLocator` and `ModuleLayer`; Spring takes over dependency injection — `GameConfig` calls `ServiceLocator` once at startup and wires the three plugin lists into `Game` via constructor injection. `App` bootstraps an `AnnotationConfigApplicationContext` instead of calling `new Game()` directly.

- `mods-mvn/` — Core, Common, JavaFX, and all Spring JARs (module path)
- `plugins/` — all plugin JARs loaded at runtime via `ServiceLocator` and `ModuleLayer`

```bash
cd AsteroidsSpring
mvn clean install
mvn exec:exec
```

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
