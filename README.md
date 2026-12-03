# Homework 6 - Java Build Tools

## Description

This project reuses the Frogger program from Homework 1 to demonstrate automated Java builds using Maven and Apache Ant. The original Java code remains unchanged.

Both build tools copy the source code, compile it, and create an executable JAR file.

## Development Environment

- IntelliJ IDEA
- Java 26
- Maven (bundled with IntelliJ IDEA)
- Apache Ant 1.10.18

## Maven

Configured in `pom.xml` using the following plugins:

- **Resources Plugin:** Copies source code to `target/copied-sources`.
- **Compiler Plugin:** Compiles copied source code into `target/classes`.
- **JAR Plugin:** Creates an executable JAR with `Main` as the main class.

### Build

```bash
mvn clean package
```

Alternatively, run `clean` and `package` from the IntelliJ Maven tool window.

### Run

```bash
java -jar target/frogger.jar
```

## Apache Ant

Configured in `build.xml` using the following targets:

- `clean`: Deletes previous Ant build files.
- `copy`: Copies source code to `build/copied-sources`.
- `compile`: Compiles copied source code into `build/classes`.
- `jar`: Creates an executable JAR in `dist`.
- `run`: Executes the JAR.

### Build

```bash
ant clean jar
```

### Run

```bash
java -jar dist/frogger.jar
```

### Build and Run

```bash
ant clean run
```

## Testing

Both build configurations were tested successfully. The Maven and Ant executable JAR files produce identical program output.