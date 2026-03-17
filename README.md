# Component-Based Systems — 1st Assignment

## AsteroidsFX

Build and install all modules, then launch the game:

```bash
mvn install
mvn exec:exec
```

`mvn install` compiles every module and copies the JARs into `mods-mvn/`. `mvn exec:exec` launches the game via the Java module path using `Core` as the entry point.

## ServiceLoaderDictionary

A standalone example demonstrating the ServiceLoader pattern with multiple providers.

```bash
cd ServiceLoaderDictionary
mvn package
mvn exec:java -pl DictionaryApp
```
