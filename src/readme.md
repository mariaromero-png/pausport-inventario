# API REST - CodeLab

## Descripción
API REST desarrollada en Java con Spring Boot para gestionar Usuarios y Productos.

## Tecnologías
- Java
- Spring Boot
- Maven

## Ejecución
1. Abrir el proyecto
2. Ejecutar ApiRestApplication
3. Acceder a http://localhost:8080

## Endpoints

### Usuarios
- GET /usuarios
- POST /usuarios
- GET /usuarios/{id}
- DELETE /usuarios/{id}
- GET /usuarios/health

### Productos
- GET /productos
- POST /productos
- GET /productos/{id}
- DELETE /productos/{id}

## Ejemplo JSON

POST /usuarios
```json
{
  "nombre": "Maria",
  "email": "maria@gmail.com"
}