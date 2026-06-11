# Proyecto JPA - Programación III

Este proyecto es un ejemplo de persistencia de datos usando **JPA** con **Hibernate** y **H2**.

## Descripción

- Se implementa un modelo de dominio con **Usuarios, Productos, Categorías y Pedidos**.
- Se realizan operaciones CRUD: crear, leer, actualizar y borrar entidades.
- Se persisten datos en una base H2 local.

## Tecnologías

- Java 21
- Hibernate 6.5
- JPA 3.1
- H2 Database
- Lombok

## Estructura principal

- `src/main/java/com/tp/Main.java` → clase principal que instancia y persiste objetos.
- `src/main/java/com/tp/jpa/model` → entidades JPA.
- `build.gradle` → configuración de dependencias y compilación.

## Cómo ejecutar

1. Clonar el repo:

```bash
git clone https://github.com/JohnTheMano/JPA-proyecto.git
cd JPA-proyecto/jpa

2. Ejecutar desde IntelliJ o terminal:
./gradlew run

3. Observar la salida en consola y la base de datos H2 en ./data/jpa_db
Funcionalidades
Crear 2 usuarios
Crear 3 categorías y 10 productos
Crear 3 pedidos con detalles
Actualizar productos
Buscar usuario por ID y mail
Borrar un producto

Observaciones
Este proyecto es para fines educativos de la Tecnicatura Universitaria en Programación de la UTN.
La base H2 se crea automáticamente en la carpeta data.