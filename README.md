# 🏦 Banking System API (NeoBank Core)

![Banner](docs/images/banner.png)

> **Un sistema bancario digital completo, seguro y escalable construido con Spring Boot 3.**  
> Incluye API REST segura, documentación Swagger y un Frontend moderno integrado.

---

## 🚀 Características Principales

Este proyecto simula el núcleo de un banco digital (NeoBank) con las siguientes capacidades:

### 🔐 Seguridad y Autenticación
*   **JWT (JSON Web Tokens)**: Seguridad de estado cero (Stateless).
*   **Roles y Permisos**: Protección de endpoints basada en roles.
*   **Encriptación**: Contraseñas hash seguro con BCrypt.

### 💸 Gestión Financiera
*   **Cuentas Múltiples**: Creación y gestión de cuentas de ahorro/corriente.
*   **Transferencias Seguras**: Movimiento de dinero entre cuentas con validación de saldo y concurrencia.
*   **Historial de Transacciones**: Auditoría completa de movimientos.

### 💻 Experiencia de Usuario
*   **Frontend Integrado**: Interfaz web moderna (HTML5/CSS3/JS) servida directamente por el backend.
*   **Dashboard Visual**: Consulta de saldo y operaciones en tiempo real.
*   **Swagger UI**: Documentación interactiva para desarrolladores.

---

## 📸 Vista Previa (Frontend)

![Dashboard UI](docs/images/ui_mockup.png)

---

## 🛠️ Tecnologías

| Categoría | Tecnología |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot 3.3 |
| **Base de Datos** | H2 (Memoria/Dev), PostgreSQL (Prod) |
| **Seguridad** | Spring Security 6, JWT |
| **Frontend** | HTML5, CSS3 (Modern), JavaScript (Vanilla) |
| **Docs** | OpenAPI 3 (Swagger UI) |
| **DevOps** | Docker, Maven |

---

## 🏁 Comenzando

 Sigue estos pasos para ejecutar el proyecto en tu máquina local.

### Prerrequisitos
*   **Java 17** o superior.
*   **Maven** instalado.

### 1. Clonar y Construir

```bash
git clone https://github.com/tu-usuario/banking-system-api.git
cd banking-system-api
mvn clean install
```

### 2. Ejecutar la Aplicación

```bash
mvn spring-boot:run
```

La aplicación iniciará en el puerto **8081**.

---

## 🖥️ Acceso al Sistema

Una vez iniciada la aplicación, tienes tres formas de interactuar:

### 1. Banca Web (Frontend)
La experiencia completa para el usuario final.
👉 **[http://localhost:8081/](http://localhost:8081/)**

### 2. Documentación API (Swagger)
Para desarrolladores que quieran probar los endpoints.
👉 **[http://localhost:8081/swagger-ui/index.html](http://localhost:8081/swagger-ui/index.html)**

### 3. Consola de Base de Datos (H2)
Para inspeccionar los datos en memoria.
*   **URL**: `http://localhost:8081/h2-console`
*   **JDBC URL**: `jdbc:h2:mem:banking_db`
*   **User**: `sa`
*   **Password**: (vacío)

---

## 🐳 Despliegue con Docker

El proyecto incluye un `Dockerfile` optimizado.

1.  **Construir la imagen:**
    ```bash
    docker build -t banking-api .
    ```

2.  **Correr el contenedor:**
    ```bash
    docker run -p 8081:8081 banking-api
    ```

---

## 📂 Estructura del Proyecto

```
src/main/
├── java/com/bank/api/
│   ├── config/       # Configuración (Seguridad, Swagger)
│   ├── controller/   # Endpoints REST
│   ├── model/        # Entidades JPA
│   ├── repository/   # Acceso a Datos
│   ├── service/      # Lógica de Negocio
│   └── security/     # Filtros JWT
└── resources/
    ├── static/       # Frontend (HTML/CSS/JS)
    └── application.properties
```

---

## 👨‍💻 Autor

Desarrollado con ❤️ para demostrar capacidades de **Backend Avanzado** y **Fullstack Integration**.
