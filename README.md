# 👕 Gestor de Ropa – Aplicación Web Java EE (Servlet + JSP + MySQL)

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Servlet](https://img.shields.io/badge/Servlet-Java_EE-FF6C37?style=for-the-badge)
![JSP](https://img.shields.io/badge/JSP-Jakarta-4479A1?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Tomcat](https://img.shields.io/badge/Tomcat-8.5-F8DC75?style=for-the-badge&logo=apachetomcat&logoColor=black)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

> Aplicación web Java EE que implementa el patrón **MVC** usando **Servlets** como controlador, **JSP** como vista y **JDBC** para acceso a datos MySQL. Permite listar prendas de ropa desde una base de datos.

---

## 🏗️ Arquitectura MVC

```
Navegador
    │
    ▼  GET /RopaController
┌───────────────────────┐
│   RopaController      │  ← Servlet (Controlador)
│   (HttpServlet)       │
└──────────┬────────────┘
           │ llama a
┌──────────▼────────────┐
│   RopaDAO             │  ← Modelo (Acceso a datos JDBC)
│   (JDBC → MySQL)      │
└──────────┬────────────┘
           │ devuelve List
┌──────────▼────────────┐
│   ropa.jsp            │  ← Vista (JSP + JSTL)
│   (tabla HTML)        │
└───────────────────────┘
```

---

## 📁 Estructura del Proyecto

```
gestor-ropa/
└── src/main/
    ├── java/org/espe/
    │   ├── controller/
    │   │   └── RopaController.java   # Servlet principal @WebServlet
    │   └── model/
    │       ├── Ropa.java             # Modelo de datos (id, nombre, precio)
    │       └── RopaDAO.java          # Acceso a BD con JDBC
    ├── resources/META-INF/
    │   ├── beans.xml                 # CDI Jakarta EE
    │   └── persistence.xml          # JPA (unidad de persistencia)
    └── webapp/
        ├── index.jsp                 # Página de bienvenida
        ├── view/
        │   └── ropa.jsp             # Vista: tabla de prendas
        └── WEB-INF/
            └── web.xml              # Configuración del Servlet
```

---

## 🧩 Clases Principales

### `Ropa.java` – Modelo
```java
public class Ropa {
    private int id;
    private String nombre;
    private double precio;
    // Constructores, getters y setters
}
```

### `RopaDAO.java` – Acceso a Datos
```java
public List listarRopa() {
    // Conexión JDBC a MySQL
    // SELECT * FROM ropa
    // Retorna List
}
```

### `RopaController.java` – Servlet Controlador
```java
@WebServlet("/RopaController")
public class RopaController extends HttpServlet {
    protected void doGet(request, response) {
        // 1. Llama a RopaDAO.listarRopa()
        // 2. Pone la lista en request.setAttribute()
        // 3. Forward a view/ropa.jsp
    }
}
```

---

## ⚙️ Configuración de Base de Datos

Edita `RopaDAO.java` con tus credenciales:

```java
private static final String URL = "jdbc:mysql://localhost:3306/instaclothes";
private static final String USER = "root";
private static final String PASSWORD = "TU_PASSWORD";
```

### Script SQL

```sql
CREATE DATABASE instaclothes;
USE instaclothes;

CREATE TABLE ropa (
    id     INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL
);

-- Datos de prueba
INSERT INTO ropa (nombre, precio) VALUES
    ('Camiseta', 15.99),
    ('Pantalón', 35.50),
    ('Chaqueta', 65.00);
```

---

## 🚀 Compilar y Desplegar

### Prerrequisitos
- Java 17+
- Maven 3.9+
- Apache Tomcat 8.5
- MySQL corriendo localmente

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/roberto1831/gestor-ropa-servlet-jsp.git
cd gestor-ropa-servlet-jsp

# 2. Compilar y generar el WAR
mvn clean package

# 3. Copiar el WAR a Tomcat
cp target/gestor-ropa-1.0-SNAPSHOT.war $TOMCAT_HOME/webapps/
```

### Acceder a la aplicación

| URL | Descripción |
|---|---|
| `http://localhost:8080/gestor-ropa/` | Página de bienvenida |
| `http://localhost:8080/gestor-ropa/RopaController` | Lista de prendas |

---

## 🛠️ Tecnologías

| Tecnología | Versión | Uso |
|---|---|---|
| Java | 17 | Lenguaje principal |
| Javax Servlet API | 4.0.1 | Controlador HTTP |
| JSP + JSTL | 1.2 | Vistas dinámicas |
| MySQL Connector | 8.0.33 | Driver JDBC |
| Apache Tomcat | 8.5 | Servidor de aplicaciones |
| Maven | 3.9+ | Gestión de dependencias |

---

## 👤 Autor

**Ing. Roberto Toapanta**  
📍 Quito, Ecuador  
🔗 [GitHub](https://github.com/roberto1831) · [LinkedIn](https://linkedin.com/in/roberto1831)

---

## 📄 Licencia

Uso académico / demostrativo.
