#  Sistema de Gestión de Mascotas - Java DAO

Este es un sistema de gestión de mascotas desarrollado en **Java SE**, que implementa el patrón de diseño **DAO (Data Access Object)** para interactuar con una base de datos MySQL. El proyecto destaca por el uso de **Enums** tanto en Java como en SQL para garantizar la integridad de los datos.

##  Características
- **CRUD Completo:** Crear, Leer, Actualizar y Eliminar mascotas.
- **Tipado Fuerte:** Uso de Enums para `Especie` y `Estado`.
- **Arquitectura MVC:** Separación de responsabilidades entre Modelo, Vista y Controlador.
- **Conexión JDBC:** Gestión eficiente de la base de datos mediante *try-with-resources*.

---

##  Tecnologías Utilizadas
* **Lenguaje:** Java 11+
* **Base de Datos:** MySQL / MariaDB
* **Librerías:** JDBC (MySQL Connector)
* **Arquitectura:** Patrón DAO y MVC

---

##  Script de la Base de Datos

Ejecuta este script en tu gestor de base de datos (MySQL Workbench, DBeaver, etc.) para crear la estructura necesaria:

```sql
CREATE DATABASE IF NOT EXISTS veterinaria_db;
USE veterinaria_db;

CREATE TABLE veterinarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especialidad VARCHAR(100) NOT NULL
);

CREATE TABLE mascotas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    especie ENUM('PERRO', 'GATO', 'EXOTICO') NOT NULL,
    estado ENUM('EN_TRATAMIENTO', 'ALTA', 'OBSERVACION') NOT NULL
);

CREATE TABLE citas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_mascota INT,
    id_veterinario INT,
    fecha DATE,
    hora TIME,
    FOREIGN KEY (id_mascota) REFERENCES mascotas(id) ON DELETE CASCADE,
    FOREIGN KEY (id_veterinario) REFERENCES veterinarios(id) ON DELETE CASCADE
);
```