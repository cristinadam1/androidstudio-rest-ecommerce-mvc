# Mobile Client for RESTful eCommerce Service (Android Studio)

Este proyecto consiste en el desarrollo de una aplicación móvil nativa para Android que actúa como cliente de un servicio web RESTful de comercio electrónico. La solución integra gestión de inventario, procesos de compra y servicios de geolocalización.

## 🏗️ Arquitectura del Sistema
La aplicación sigue el patrón de diseño **Modelo-Vista-Controlador (MVC)** para garantizar una separación clara de responsabilidades:

* **Modelo (Model):** Define la estructura de datos (`Product`, `OrderRequest`, `OrderResponse`). Utiliza **Gson** para la serialización JSON y una clase `CartManager` (Singleton) que emplea **SharedPreferences** para la persistencia del carrito de compras.
* **Vista (View):** Diseñada mediante archivos XML en `res/layout`, utilizando componentes como `RecyclerView` para una visualización eficiente de listas.
* **Controlador (Controller):** Las `Activities` gestionan la lógica de interacción, la comunicación asíncrona mediante **Retrofit** y la navegación entre pantallas con `Intents`.

## 🚀 Funcionalidades Principales

* **Catálogo e Interacción:** Visualización dinámica de productos y detalles individuales.
* **Gestión de Carrito:** Persistencia de artículos entre sesiones de usuario.
* **Proceso de Checkout:** Envío de pedidos al servidor REST mediante peticiones asíncronas.
* **Geolocalización:** Integración con **Google Maps API** para localizar puntos de venta físicos y mostrar la ubicación del usuario.
* **Gestión Administrativa:** Panel protegido por credenciales que permite realizar operaciones **CRUD** (Crear, Editar, Eliminar) en el catálogo de productos.

## 🛠️ Tecnologías y Dependencias
* **Android Studio:** Entorno de desarrollo (Java).
* **Retrofit 2:** Cliente para el consumo de la API REST.
* **Gson:** Conversión de objetos Java a JSON.
* **Google Maps SDK:** Implementación de mapas y geoposicionamiento.
* **JUnit:** Pruebas unitarias para validar la lógica de negocio.



## 🗂️ Estructura del Repositorio

El repositorio está organizado siguiendo los requisitos de entrega del proyecto:

* 📂 **`AppSource/`**: Contiene el código fuente completo listo para ser ejecutado en Android Studio.
    * `src/main/java`: Paquetes organizados en `adapters`, `api`, `managers`, `models` y `views`.
    * `src/main/res`: Recursos XML de layout, menús y valores.
* 📂 **`Docs and Tests/`**: Documentación complementaria y validación de software.
    * `Manual de usuario.pdf`: Instrucciones detalladas de uso.
    * `Documentación técnica.pdf`: Detalles de arquitectura, diagramas de clases y flujo de datos.
    * `javadoc/`: Documentación técnica generada del código fuente.
    * `Pruebas/`: Reportes de tests unitarios y archivos de prueba (`TestLogicaCarrito`, `TestPedido`, `TestProducto`).

## 📡 Endpoints Utilizados
* `GET /api/products`: Obtención del catálogo.
* `POST /api/carts`: Envío de pedidos de compra.
* `POST/PUT/DELETE /api/products`: Gestión del inventario (requiere autenticación).

---
**Autor:** [cristinadam1](https://github.com/cristinadam1)
