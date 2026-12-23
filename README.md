# EDAVIX – Gestión de Obras y Avisos

Aplicación web desarrollada con **Spring Boot** para la gestión de obras y avisos, con autenticación de usuarios, control de permisos y recuperación de contraseñas.

## Descripción

EDAVIX es una aplicación web que permite gestionar información relacionada con obras y avisos mediante una interfaz web intuitiva.

El proyecto incorpora un sistema de autenticación basado en Spring Security, inicio de sesión mediante proveedores externos y recuperación de contraseñas por correo electrónico.

## Funcionalidades principales

- **Gestión de obras:** creación, consulta, edición y administración de obras.
- **Gestión de avisos:** registro y administración de avisos asociados al sistema.
- **Autenticación:** inicio de sesión mediante usuario y contraseña.
- **OAuth2:** autenticación con cuentas de Google y GitHub.
- **Gestión de usuarios:** administración de usuarios y roles.
- **Control de acceso:** protección de páginas y funcionalidades según los permisos del usuario.
- **Recuperación de contraseñas:** envío de enlaces de recuperación por correo electrónico.
- **Internacionalización:** soporte de idiomas español e inglés.
- **Páginas de error:** gestión personalizada de errores 403, 404 y 500.

## Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje de programación |
| Spring Boot | Framework principal |
| Spring Security | Autenticación y autorización |
| Spring Data JPA | Persistencia de datos |
| Hibernate | ORM |
| Thymeleaf | Motor de plantillas |
| MariaDB | Base de datos |
| Maven | Gestión de dependencias |
| Lombok | Reducción de código repetitivo |
| OAuth2 | Autenticación externa |
| SMTP | Envío de correos electrónicos |
| HTML / CSS | Interfaz web |

## Requisitos previos

Para ejecutar el proyecto necesitas:

- Java JDK 21.
- Maven (o utilizar el Maven Wrapper incluido).
- MariaDB.
- Docker (opcional, si deseas ejecutar MariaDB mediante contenedor).
- Credenciales de Google OAuth2 y GitHub OAuth2 si quieres utilizar el inicio de sesión externo.
- Configuración SMTP para la recuperación de contraseñas.

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/FranFdez9/EDAVIX.git
```

Entrar en la carpeta del proyecto:

```bash
cd EDAVIX
```

### 2. Configurar las variables de entorno

Crear un archivo `.env` en la raíz del proyecto.

Añadir las variables necesarias para la conexión a la base de datos, OAuth2 y SMTP:

```env
DB_PASSWORD=tu_contraseña

GOOGLE_CLIENT_ID=tu_google_client_id
GOOGLE_CLIENT_SECRET=tu_google_client_secret

GITHUB_CLIENT_ID=tu_github_client_id
GITHUB_CLIENT_SECRET=tu_github_client_secret

SPRING_MAIL_USERNAME=tu_correo
SPRING_MAIL_PASSWORD=tu_contraseña_de_aplicacion
```

**Importante:** configura también las demás variables de conexión a MariaDB que utilice `application.properties`.

El archivo `.env` contiene información privada y no debe subirse al repositorio.

### 3. Configurar la base de datos

Asegúrate de tener MariaDB funcionando y crea la base de datos correspondiente:

```sql
CREATE DATABASE obra_aviso_db;
```

Comprueba que los parámetros de conexión de `application.properties` coinciden con tu configuración local.

### 4. Ejecutar la aplicación

En Linux:

```bash
set -a
source .env
set +a
./mvnw spring-boot:run
```

También puedes compilar el proyecto previamente:

```bash
./mvnw clean install
```

### 5. Acceder a la aplicación

Una vez iniciada la aplicación, accede desde el navegador:

**http://localhost:8080**

## Configuración OAuth2

Para habilitar el inicio de sesión con Google y GitHub es necesario registrar una aplicación OAuth2 en cada proveedor.

Direcciones de redirección locales:

**Google:**
```text
http://localhost:8080/login/oauth2/code/google
```

**GitHub:**
```text
http://localhost:8080/login/oauth2/code/github
```

Los identificadores y secretos deben configurarse mediante variables de entorno.

## Estructura del proyecto

```text
EDAVIX/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── org/iesalixar/daw2/franfernandez/
│       │       └── obra_aviso_webapp/
│       │           ├── config/
│       │           ├── controller/
│       │           ├── dto/
│       │           ├── entity/
│       │           ├── handler/
│       │           ├── repository/
│       │           └── service/
│       │
│       └── resources/
│           ├── templates/
│           │   ├── avisos/
│           │   ├── obras/
│           │   ├── login/
│           │   ├── mail/
│           │   ├── reset-password/
│           │   └── error/
│           ├── application.properties
│           ├── data.sql
│           ├── schema.sql
│           ├── messages_es.properties
│           └── messages_en.properties
│
├── .gitignore
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Seguridad

El proyecto utiliza Spring Security para proteger los recursos y controlar el acceso de los usuarios.

Además, incorpora:

- Autenticación mediante credenciales.
- Inicio de sesión con proveedores OAuth2.
- Gestión de roles y permisos.
- Codificación de contraseñas mediante BCrypt.
- Tokens para la recuperación de contraseñas.
- Configuración de credenciales mediante variables de entorno.

## Autor

**Fran Fernández**

- GitHub: [@FranFdez9](https://github.com/FranFdez9)
- Proyecto: [EDAVIX](https://github.com/FranFdez9/EDAVIX)

---

Desarrollado como proyecto de aplicación web utilizando tecnologías del ecosistema Java y Spring.
