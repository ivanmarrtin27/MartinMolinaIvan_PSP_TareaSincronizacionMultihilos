# PSP — Tarea de sincronización multihilos

Autor: **Iván Martín Molina**

Proyecto Gradle con dos ejercicios de sincronización en Java:

- **Relevos**: carrera de relevos con 4 hilos que se pasan el testigo.
- **SuperMarket**: simulación de supermercado con clientes y cajas sincronizadas.

## Requisitos

- JDK 17+ (o el JDK configurado en el IDE)
- Gradle Wrapper incluido (`gradlew` / `gradlew.bat`)

## Cómo ejecutar

### Relevos

```bash
./gradlew runRelevos
```

En Windows:

```bash
gradlew.bat runRelevos
```

### SuperMarket

Pide por consola el número de clientes (M) y de cajas (N), o bien recibe esos valores por argumentos:

```bash
./gradlew runSuperMarket
```

```bash
./gradlew runSuperMarket --args="5 2"
```

En Windows:

```bash
gradlew.bat runSuperMarket
gradlew.bat runSuperMarket --args="5 2"
```

También se pueden lanzar desde VS Code / Cursor con las configuraciones de `.vscode/launch.json` (**Relevos**, **SuperMarket Main**, **SuperMarket (args 5 2)**).
