# FoodFlow

# 🥗 FoodFlow API

Un proyecto para aplicar de manera practica todo lo aprendido. Sigue en proceso y algunas funcionalidades pueden  no estar aplicadas.

---

## 🏗️ Arquitectura y Decisiones Técnicas

El proyecto sigue una arquitectura hexagonal para aprender como funciona esta arquitectura:

* **Domain:** Entidades puras, *Value Objects*, reglas de validación de negocio e interfaces de puertos de salida (*Repositories*). 
* **Application:** Casos de uso (*Services*), puertos de entrada y mapeo de datos mediante **MapStruct** para evitar exponer entidades de dominio en la capa web.
* **Infrastructure:** Adaptadores de entrada (Controladores REST, manejo global de excepciones, filtros de seguridad) y adaptadores de salida (Persistencia en **MongoDB**).

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 21
* **Framework:** Spring Boot 3.x (Spring Web, Spring Security, Spring Data MongoDB, Spring Validation)
* **Base de Datos:** MongoDB (contenedorizado con Docker)
* **Seguridad:** Autenticación y autorización *stateless* mediante **JWT (JSON Web Tokens)**
* **Mapeo de Objetos:** MapStruct & Lombok
* **Contenedores:** Docker & Docker Compose
* **Build Tool:** Maven

---

## ✨ Funcionalidades Principales

* **Autenticación y Usuarios:** Registro e inicio de sesión seguro con generación y validación de tokens JWT.
* **Gestión de Alimentos:** Creación, lista de alimentos creados, desglose de macronutrientes, calorías por porción / por día / por la semana en su totalidad.
* **Registro Diario:** Registro diario de los alimentos consumidos, calculando automática mente la ingesta de macronutrientes 
* **Validación de Dominio:** Control de integridad de datos directamente en los modelos de dominio (evitando estados inválidos desde la creación).

---

## 🚀 Instalación y Ejecución Local

### Prerrequisitos
* JDK 21 instalado
* Maven 3.8+
* Docker y Docker Compose (para levantar MongoDB)

### Pasos

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/alessandro-sbrofati/food-flow.git](https://github.com/alessandro-sbrofati/food-flow.git)
   cd food-flow
