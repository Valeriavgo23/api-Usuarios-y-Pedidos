# Mini Proyecto Spring Boot - Usuarios y Pedidos

Este proyecto es una API REST desarrollada en Java utilizando Spring Boot.
Implementa validaciones, arquitectura por capas y conexión a una base de datos
NoSQL MongoDB.

## 🛠 Tecnologías utilizadas
- Java
- Spring Boot
- Spring Validation
- MongoDB
- Postman (para pruebas HTTP)

## 📐 Arquitectura
El proyecto sigue una arquitectura por capas:

- **Controller:** Maneja las solicitudes HTTP
- **Service:** Contiene la lógica de negocio
- **Repository:** Acceso a datos con MongoDB
- **Model:** Clases de dominio (Usuario y Pedido)

## 📦 Modelos
- **Usuario:** Representa a los usuarios del sistema
- **Pedido:** Representa los pedidos realizados por un usuario  
  Existe una relación entre Usuario y Pedido

## 🔗 Endpoints
Los endpoints fueron probados utilizando Postman.

Ejemplo:
- POST /api/usuarios
- GET /api/usuarios/{id}
- POST /api/pedidos

## 📄 Documentación
- La documentación del código se realiza utilizando **JavaDoc**

## ▶️ Ejecución
1. Clonar el repositorio
2. Configurar MongoDB
3. Ejecutar la aplicación con Spring Boot
