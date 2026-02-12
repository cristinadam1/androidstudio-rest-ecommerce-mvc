# CarritoComprasApp

Aplicación nativa Android de comercio electrónico desarrollada en Java para Práctica 3 de la asignatura Desarrollo de Sistemas de Software basados en Componentes y Servicios. 
Permite la visualización de un catálogo de productos previamente añadidos, gestión de carrito de compras, realización de pedidos, geolocalización de tiendas y administración de productos mediante una API RESTful.

## 1. Instrucciones de instalación y ejecución de la app

Para poner en marcha el proyecto, hay que hacer lo siguiente:

1.  **Requisitos previos:**
    *   Tener Android Studio instalado
    *   Tener el servidor Backend (Spring Boot) ejecutándose en el puerto `8080`, en concreto el proyecto que se ha subido en la entrega de la Práctica 1 con nombre "carrito-compras-P3"

2.  **Abrir el proyecto:**
    *   Descomprir el archivo `DelAguilaMartinCristina_AppSource.zip`.
    *   En Android Studio, seleccionar **File > Open** e ir hasta la carpeta del proyecto

3.  **Configuración de la API:**
    *   La aplicación está configurada para conectar al emulador mediante `http://10.0.2.2:8080/`
    *   Para abrirla en un móvil, hay que editar la variable `BASE_URL` en `src/main/java/com/cristina/carritocompras/api/ApiClient.java` con la IP local

4.  **Ejecución:**
    *   Sincronizar el proyecto con Gradle (`Sync Project`)
    *   Seleccionar un emulador y darle al botón **Run**

5.  **Acceso al panel de administración:**
    *   Desde el menú de la pantalla principal, seleccionar el emoticono de persona (admin). Las credenciales son las siguientes:
    *   **Usuario:** `admin`
    *   **Contraseña:** `admin`

## 2. Dependencias usadas

El proyecto usa las siguientes librerías externas para su funcionamiento:

*   **Retrofit 2 (`com.squareup.retrofit2`):** Cliente HTTP para la comunicación con la API.
*   **Gson (`com.google.code.gson`):** Librería para serializar y deserializar objetos Java a formato JSON y viceversa.
*   **Glide (`com.github.bumptech.glide`):** Gestión de carga y caché de imágenes desde URLs.
*   **Google Play Services (`com.google.android.gms`):**
    *   `play-services-maps`: Para el mapa interactivo de Google Maps.
    *   `play-services-location`: Para la geolocalización del usuario.
*   **Espresso y JUnit:** Para la ejecución de pruebas unitarias e instrumentadas de interfaz.

## 3. Estructura de carpetas y organización del código

El código fuente está en `src/main/java/com/cristina/carritocompras/` y se organiza de la siguiente manera:

*   **`api/`**:
    *   `ApiClient.java`: configuración del cliente Retrofit.
    *   `ApiService.java`: definición de los endpoints de la API.
*   **`models/`**: clases de datos (`Product`, `OrderRequest`, `OrderProduct`, `OrderResponse`).
*   **`adapters/`**:
    *   `ProductAdapter.java`: adaptador para el catálogo principal.
    *   `CartAdapter.java`: adaptador para la visualización del carrito.
    *   `AdminProductAdapter.java`: adaptador para el panel de administración.
*   **`views/`**: contiene las actividades (pantallas) de la aplicación.
    *   `MainActivity.java`: catálogo y filtrado de productos.
    *   `CartActivity.java`: gestión visual del carrito.
    *   `CheckoutActivity.java`: proceso de confirmación de compra.
    *   `MapsActivity.java`: geolocalización y visualización del mapa.
    *   `ProductDetailActivity.java`: vista detallada de un producto.
    *   `AdminLoginActivity.java`, `AdminDashboardActivity.java`, `AddProductActivity.java`, `EditProductActivity.java`: gestión administrativa de productos.
*   **`managers/`**:
    *   `CartManager.java`: Singleton encargado de la lógica del carrito y persistencia local (SharedPreferences).

## 4. Lista de endpoints API utilizados y su descripción

La aplicación interactúa con los siguientes recursos del servidor:

| Método HTTP | Endpoint | Descripción                                                                                                                |
| :--- | :--- |:---------------------------------------------------------------------------------------------------------------------------|
| **GET** | `/api/products` | Obtener la lista completa de productos. Admite el parámetro `category` para filtrar                                        |
| **POST** | `/api/products` | Crear un nuevo producto en la base de datos (se usa en el panel Admin)                                                     |
| **PUT** | `/api/products/{id}` | Actualiza los datos de un producto existente identificado por su ID (para modificaciones)                                  |
| **DELETE** | `/api/products/{id}` | Elimina un producto del catálogo                                                                                           |
| **POST** | `/api/carts` | Envía la confirmación del pedido (Checkout). El cuerpo de la petición incluye el ID de usuario, fecha y lista de productos |
