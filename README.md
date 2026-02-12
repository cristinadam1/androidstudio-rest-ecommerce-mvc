# Mobile Client for RESTful eCommerce Service (Android Studio)

Este repositorio contiene el desarrollo de un cliente móvil responsivo desarrollado en **Java/Android**, integrado con un backend RESTful para la gestión de un catálogo comercial, carrito de compras y geolocalización.

## 🏗️ Arquitectura y Diseño de Software
La aplicación implementa una arquitectura basada en el patrón **Modelo-Vista-Controlador (MVC)**, garantizando una separación clara de responsabilidades:

* [cite_start]**Model:** Clases POJO (`Product`, `OrderRequest`) serializadas con **Gson** y gestión de estado mediante un `CartManager` (Singleton) con persistencia en `SharedPreferences`[cite: 59, 60].
* [cite_start]**View:** Interfaces dinámicas implementadas en XML mediante `RecyclerView` para optimizar el rendimiento en listas extensas[cite: 57, 58].
* **Controller:** Actividades que orquestan la lógica de negocio y la navegación mediante `Intents`.



## 🚀 Funcionalidades Implementadas

* **Catálogo e Interacción:** Visualización de stock y navegación detallada de productos.
* [cite_start]**Gestión de Carrito:** Persistencia de artículos entre sesiones mediante almacenamiento clave-valor local[cite: 59, 60].
* [cite_start]**Integración Geoespacial:** Uso de **Google Maps API** para localizar el almacén físico en relación con la ubicación actual del usuario[cite: 24, 25].
* [cite_start]**Panel Administrativo:** Módulo protegido (Login) para personal autorizado que permite operaciones **CRUD** (Crear, Editar, Eliminar) directamente en el servidor[cite: 27, 28].

## 🛠️ Tecnologías Utilizadas
* [cite_start]**Retrofit:** Cliente para el consumo asíncrono de la API REST[cite: 7].
* [cite_start]**Gson:** Conversión de datos JSON a objetos Java[cite: 7].
* [cite_start]**Google Maps SDK:** Visualización de mapas y marcadores[cite: 23].
* **JUnit:** Pruebas unitarias para validar la lógica del carrito y pedidos.

## 🗂️ Estructura del Repositorio

El proyecto se organiza en dos bloques principales:

* 📂 **`AppSource/`**: Contiene el código fuente completo ejecutable en Android Studio.
    * `src/main/java`: Organización por paquetes (`adapters`, `api`, `managers`, `models`, `views`).
    * `src/main/res`: Recursos visuales y layouts.
* 📂 **`Docs and Tests/`**: Documentación complementaria y reportes de calidad.
    * [cite_start]`Manual de usuario.pdf`: Guía de uso de la aplicación[cite: 51].
    * [cite_start]`Documentación técnica.pdf`: Detalles de arquitectura y diagramas de clase[cite: 53].
    * `javadoc/`: Documentación generada automáticamente del código fuente.
    * [cite_start]`Pruebas/`: Reportes de tests unitarios y archivos de prueba (`TestLogicaCarrito`, `TestPedido`, etc.)[cite: 55].

## 📡 Endpoints Consumidos
La aplicación interactúa con los siguientes servicios del servidor:
* `GET /api/products`: Obtención del catálogo.
* `POST /api/carts`: Procesamiento de pedidos de compra.
* `POST/PUT/DELETE /api/products`: Gestión administrativa del inventario (requiere autenticación).

---
**Autor:** [cristinadam1](https://github.com/cristinadam1)
