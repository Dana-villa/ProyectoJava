# TecnoStore - Sistema de Gestión de Ventas de Celulares

Este proyecto es una aplicación de consola desarrollada en **Java** para automatizar el control de inventario, clientes y ventas de la tienda minorista **TecnoStore**.

## 🚀 Características
* **Gestión de Inventario:** Control de teléfonos celulares por marca, precio, gama y stock.
* **Persistencia SQL:** Conexión y almacenamiento en base de datos MySQL (JDBC).
* **Manejo de Transacciones:** Garantía de coherencia de stock al procesar ventas.
* **Stream API & Lambda:** Reportes ágiles y filtrados en tiempo real.
* **Patrones Aplicados:** Pattern Factory para instanciación y DAO para separación de capas.

## 🛠️ Tecnologías Utilizadas
* Java 17+
* Apache NetBeans IDE
* MySQL Server & JDBC Driver
* Maven (Gestión de dependencias)

## 🗄️ Configuración de la Base de Datos
1. Ejecutar el script `tecnostore_db.sql` en tu gestor MySQL local.
2. Verificar la URL, usuario y contraseña en la clase `ConexionDB.java`.

## 📁 Estructura del Proyecto
* `com.tecnostore.model`: Clases de dominio del negocio.
* `com.tecnostore.factory`: Implementación del patrón Factory.
* `com.tecnostore.persistence`: Conexión a la BD y DAOs.
* `com.tecnostore.util`: Validaciones y manejo de archivos de texto.
* `com.tecnostore.service`: Lógica de negocio avanzada con Streams.

![camptura](Java.jpg)
