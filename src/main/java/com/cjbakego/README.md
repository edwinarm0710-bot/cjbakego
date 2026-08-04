# 🥐 CJBakeGo - Backend REST API (Spring Boot)

Proyecto backend desarrollado como parte de la evidencia del SENA. Administra el inventario y catálogo de productos para la plataforma **CJBakeGo**.

---

## 🛠️ Justificación de la Selección del Framework

Se seleccionó **Spring Boot (Java)** por las siguientes razones técnicas:
1. **Robustez y Escalabilidad:** Es el estándar de la industria empresarial para el desarrollo de APIs REST seguras y de alto rendimiento.
2. **Estructura en Capas (MVC):** Facilita la separación limpia de responsabilidades (Modelo, Repositorio, Servicio y Controlador).
3. **Integración con ORM (Spring Data JPA / Hibernate):** Permite interactuar con la base de datos MySQL mediante clases de Java, automatizando la creación de tablas y consultas CRUD.

---

## 🗄️ Base de Datos

* **Motor:** MySQL
* **Base de datos:** `cjbakego`
* **Tabla principal:** `productos`

---

## 📡 Endpoints de la API REST (`/api/productos`)

| Método HTTP | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/api/productos` | Obtener la lista completa de productos |
| **GET** | `/api/productos/{id}` | Obtener un producto por su ID |
| **POST** | `/api/productos` | Crear/registrar un nuevo producto |
| **PUT** | `/api/productos/{id}` | Actualizar un producto existente por ID |
| **DELETE** | `/api/productos/{id}` | Eliminar un producto por ID |

---

## ⚙️ Requisitos para Ejecución

1. Tener instalado **Java JDK 17** o superior.
2. Servidor de **MySQL** activo en `localhost:3306`.
3. Ejecutar `./mvnw spring-boot:run` o correr `CjbakegoApplication.java` desde el IDE.