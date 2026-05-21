# Documento de Requerimientos Finales y Guia Tecnica

Este documento consolida los requerimientos del nuevo sistema y define como debe desarrollarse tecnicamente, reutilizando la arquitectura y tecnologias del proyecto POS.

---

## 1. Arquitectura Base de microservicios de negocio

La solucion debe respetar el blueprint de capas por microservicio:
- API -> Application -> Domain -> Infrastructure.
- Controladores REST reactivos con Spring WebFlux, delgados y sin logica de negocio.
- Capa Application con DTOs, mapeadores explicitos y servicios de caso de uso.
- Capa Domain con entidades y repositorios como puertos, sin dependencia de Spring.
- Capa Infrastructure con adaptadores JPA, entidades persistentes, mapeadores y configuracion tecnica.
- Crear una configuracion de workspace para abrir todos los servicios en un workspace

Estandares transversales:
- Java 25 y Spring Boot 4.0.6.
- Spring Cloud 2025.1.1.
- Persistencia relacional con Spring Data JPA y SQL Server.
- Validaciones con Spring Validation y manejo de errores con excepciones especificas.
- Seguridad con Spring Security donde aplique.
- Observabilidad basica con Actuator.
- Configuracion externa con Config Server y descubrimiento con Eureka.
- Pruebas ArchUnit para evitar dependencias indebidas y ciclos entre capas.

---

## 2. Proyectos Requeridos

La solucion debe componerse de cinco (5) proyectos:

### 2.1. Eureka Server
- Nombre sugerido: `service-registry`
- Puerto: `8761`
- Responsabilidad: registro y descubrimiento de servicios.

### 2.2. API Gateway
- Nombre sugerido: `gateway-server`
- Puerto: `8080`
- Responsabilidad: punto de entrada unico, enrutamiento dinamico y politicas transversales.
- Debe integrarse con Eureka para resolver destinos.

### 2.3. Config Server
- Nombre sugerido: `config-server`
- Puerto: `8888`
- Repositorio de configuracion: `https://github.com/arielGsDev/config-data.git`
- Debe exponer propiedades por ambiente en `.properties` o `.yml`.

### 2.4. Microservicio de Nombres
- Nombre: `ms_ariel`
- Puerto: `8081`
- Responsabilidades tecnicas:
  - Registrarse en Eureka.
  - Consumir configuracion desde Config Server.
  - Implementar CRUD completo con persistencia.
  - Consumir el microservicio de apellidos via OpenFeign.

### 2.5. Microservicio de Apellidos
- Nombre: `ms_gavilanes`
- Puerto: `8082`
- Responsabilidades tecnicas:
  - Registrarse en Eureka.
  - Implementar CRUD completo con persistencia.

---

## 3. Requerimientos Funcionales y Modelos de Datos

Ambos microservicios de negocio deben aplicar validaciones estrictas en DTOs y entidades persistentes para campos obligatorios y reglas de negocio.

### 3.1. Microservicio `ms_ariel`

Modelo de Datos:
- `id`: Long, identificador autoincremental.
- `nombre`: String, obligatorio, no vacio.
- `edad`: Int, obligatorio, valor positivo.
- `fechaNacimiento`: Date, obligatorio, formato valido.

Endpoints minimos:
- GET `/nombres`
- GET `/nombres/{id}`
- POST `/nombres`
- PUT `/nombres/{id}`
- DELETE `/nombres/{id}`

### 3.2. Microservicio `ms_gavilanes`

Modelo de Datos:
- `id`: Long, identificador autoincremental.
- `apellido`: String, obligatorio, no vacio.
- `salario`: Float, obligatorio, mayor o igual a 0.
- `activo`: Boolean, por defecto `true`.

Endpoints minimos:
- GET `/apellidos`
- GET `/apellidos/{id}`
- POST `/apellidos`
- PUT `/apellidos/{id}`
- DELETE `/apellidos/{id}`

---

## 4. Comunicacion Inter-Microservicios

`ms_ariel` debe consumir datos de `ms_gavilanes` usando OpenFeign.

Endpoint de composicion requerido en `ms_ariel`:
- Metodo: GET
- Ruta: `/nombres/completo/{idNombre}/{idApellido}`

Ejemplo de respuesta:
```json
{
  "nombre": "Ariel",
  "apellido": "Gavilanes",
  "nombreCompleto": "Ariel Gavilanes"
}
```

---

## 5. Guia Tecnica de Implementacion

### 5.1. Estructura de capas por microservicio de negocio
- API: controladores WebFlux, manejo de request/response, DTOs, validacion de entrada.
- Application: casos de uso, mapeadores explicitos DTO <-> Domain.
- Domain: entidades, reglas de negocio, repositorios como puertos.
- Infrastructure: adaptadores JPA, entidades persistentes, mapeadores, configuracion tecnica.

### 5.2. Persistencia y repositorios
- Usar Spring Data JPA con SQL Server (sa - 1234).
- Base de datos (identitys)


### 5.3. Configuracion y descubrimiento
- Todos los servicios deben usar `spring.config.import=optional:configserver:http://localhost:8888`.
- Registrar `ms_ariel`, `ms_gavilanes` y `gateway-server` en Eureka.

### 5.5. Calidad y pruebas
- Validar DTOs con anotaciones de Spring Validation.
- Manejo de errores mediante excepciones especificas y respuestas claras.
