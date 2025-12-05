# Proyecto Final: ORM Data Manager (Sakila DB)

**Universidad Autónoma de Santo Domingo (UASD)**
* **Facultad:** Ciencias
* **Escuela:** Informática
* **Materia:** INF514 - Programación II (Java)
* **Estudiante:** Jaycob Ricardo Gómez Ortiz
* **Matricula:** 100529648

---

## Proyecto Sakila CRUD / ORM (Simplificado)

Este proyecto es una implementación básica de CRUD utilizando la base de datos Sakila, el modelo oficial de MySQL para renta de películas.
El propósito es demostrar el uso de entidades, controladores y una capa de acceso a datos usando SQL desde Java.

## Funcionalidades Principales

**El programa permite:**

* Listar y crear Countries

* Listar y crear Cities

* Listar y crear Addresses

* Listar y crear Customers

* Listar Films

* Rentar películas

* Listar rentas realizadas

Todo funcionando desde un menú por consola, sin interfaz gráfica.

## Estructura del Proyecto

src/
└── com.sakila/
              ├── App.java 
              ├── controllers/
              ├── data/
              ├── entity/
              └── db/

## Arquitectura

El proyecto usa un patrón tipo MVC + mini ORM:

* Entity → Clases que representan tablas (Country, City, Film, Rental, etc.)

* DataContext → Clase genérica para manejar CRUD

* Controller → Orquesta operaciones y carga datos en memoria

* App → Vista por consola

* Renta de Películas

* Para rentar una película:

* El usuario escribe un customer ID

* Escribe un film ID

* El sistema busca un inventario disponible

* Si existe → registra el Rental

* Si no → indica “Film not available”

* Requisitos

* Java 17+

* MySQL con la base Sakila

* Conector MySQL (JAR) si aplica

* Ejecutar App.java

## Notas Importantes

* No se implementó un ORM completo; es una versión simplificada suficiente para fines académicos.

* Se usan consultas SQL directas.

* Algunas relaciones se gestionan con carga “lazy” para evitar consultas profundas.

* El proyecto funciona mientras MySQL esté disponible.

## Estado del Proyecto

**El proyecto cumple:**

* CRUD básico por entidad

* Renta de películas funcional

* Modelo Sakila representado en entidades

* Consola funcional con menús

* No se implementaron:

* Devolución de películas

* Staff y tiendas completas

* Validaciones avanzadas