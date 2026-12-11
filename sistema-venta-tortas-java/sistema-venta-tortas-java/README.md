# Sistema de Venta de Tortas (Java)

Proyecto base en Java estándar (sin dependencias externas) diseñado para realizar pruebas de edición, compilación y control de versiones (Git) entre distintos IDEs (IntelliJ IDEA, VS Code, Cursor, Eclipse, NetBeans).

## Estructura del Proyecto

```text
sistema-venta-tortas-java/
├── src/
│   └── com/
│       └── torteria/
│           ├── Main.java          # Punto de entrada y menú en consola
│           ├── Torta.java         # Modelo de producto
│           ├── Inventario.java    # Catálogo y búsqueda de tortas
│           └── Pedido.java        # Gestión de ítems, total y generación de ticket
├── docs/
│   └── notas.md                   # Bitácora para probar commits entre IDEs
├── .gitignore                     # Archivos compilados y configuraciones de IDEs
└── README.md                      # Documentación general
```

## Requisitos

- JDK 11 o superior.

## Compilación y Ejecución desde Terminal

Desde la raíz del proyecto:

```bash
javac -d bin src/com/torteria/*.java
java -cp bin com.torteria.Main
```
