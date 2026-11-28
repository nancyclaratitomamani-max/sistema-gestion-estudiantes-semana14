# Sistema de Gestión de Estudiantes

## Descripción
Aplicación web para registrar, consultar, actualizar y eliminar estudiantes. El frontend se conecta a una API REST desarrollada con Spring Boot que guarda los datos en MySQL.

## Tecnologías
- HTML5, CSS3, Bootstrap y JavaScript
- API REST con Spring Boot 3.5.7
- Spring Data JPA
- MySQL (XAMPP en entorno local)
- Java 17 y Maven

## Estructura
- `frontend-estudiantes/`: interfaz web (index.html, style.css, app.js)
- `backend/`: API REST Spring Boot (controller, entity, repository)
- `backend/extras/`: scripts SQL y cuerpos de prueba para Postman

## Requisitos
- Java 17 y Maven
- MySQL (XAMPP)
- Navegador web y Visual Studio Code con la extensión Live Server
- NetBeans (opcional, para ejecutar el backend)

## Ejecución local
1. Iniciar MySQL desde XAMPP y crear la base de datos `bd_estudiantes` (script en `backend/extras/1_crear_bd.sql`).
2. Ejecutar el backend (proyecto `backend`) hasta ver `Started EstudiantesApplication`. La API queda en `http://localhost:8080/api/estudiantes`.
3. Abrir la carpeta `frontend-estudiantes` en VS Code e iniciar Live Server (puerto 5500).
4. Abrir la aplicación en el navegador.

## Endpoints
| Método | Ruta | Descripción |
|--------|------|-------------|
| GET | `/api/estudiantes` | Lista todos los estudiantes |
| GET | `/api/estudiantes/{id}` | Busca un estudiante por id |
| POST | `/api/estudiantes` | Registra un estudiante |
| PUT | `/api/estudiantes/{id}` | Actualiza un estudiante |
| DELETE | `/api/estudiantes/{id}` | Elimina un estudiante |

## Autor
Nancy Clara Tito Mamani
Programa de Estudios APSTI - IESTP Huancané
Asesor: Ing. Henry Chura Sotomayor
