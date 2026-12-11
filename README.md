

# 🥗 FoodFlow API


## 📖 Descripción

El objetivo de esta app es darte libertad de gestionar tus comidas de una manera "modular". Puedes guardar ingredientes personalizados y con ellos crear platos, con los cuales puedes crear días ya predeterminados con las comidas que tú elijas y con esos días puedes organizar semanas enteras que podrás usar para organizar tus comidas semanales.

## 🎯 Objetivo y Estado del Proyecto

> Este proyecto es personal y lo uso como una manera de aplicar lo que he aprendido y mejorar.

> 🚧 **Estado actual:** Está en desarrollo y puede que al momento de probarlo no funcione o algunas funcionalidades no estén aplicadas.

-- 
                                                         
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
* **Registro Diario:** Registro diario de los alimentos consumidos, calculando automáticamente la ingesta de macronutrientes 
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
