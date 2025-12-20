# Sistema de Venta de Entradas de Cine

Aplicación de escritorio desarrollada en Java que permite gestionar la venta de entradas para un cine, incluyendo registro de clientes, visualización de salas y compra de entradas mediante una interfaz gráfica.

## Descripción

El sistema permite a los usuarios registrarse o iniciar sesión como clientes, seleccionar una sala y una película, visualizar el estado de las butacas y comprar entradas.  
El estado completo del cine (salas, butacas, clientes y entradas) se persiste automáticamente utilizando serialización, permitiendo retomar la información al reiniciar la aplicación.

## Funcionalidades

- Registro e inicio de sesión de clientes
- Visualización de salas y películas disponibles
- Visualización del estado de las butacas (libres y reservadas)
- Compra de entradas para una función seleccionada
- Confirmación de compra
- Visualización de entradas compradas
- Persistencia automática del estado del sistema mediante serialización

## Modelo del dominio

La aplicación se organiza a partir de las siguientes entidades principales:

- **Cliente**: nombre, email y contraseña
- **Butaca**: número, fila y estado (libre o reservada)
- **Sala**: número, película y matriz de butacas
- **Entrada**: cliente, sala y butaca asignada
- **Cine**: contiene la colección de salas y entradas

## Persistencia de datos

El estado del sistema se guarda automáticamente al cerrar la aplicación mediante serialización en un archivo (`cine.ser`).  
Al iniciar la aplicación, si el archivo existe, los datos se cargan para continuar con el estado previo.

## Interfaz gráfica

La aplicación cuenta con una interfaz desarrollada con JavaFX que incluye:

- Pantalla de login y registro de usuarios
- Pantalla de selección de sala y película
- Visualización gráfica de butacas disponibles y reservadas
- Confirmación de compra de entradas
- Resumen de entradas compradas

## Tecnologías

- Java
- JavaFX
- Serialización de objetos

## Estructura del proyecto

cine/  
├─ controlador/ → Lógica de login, compra, navegación  
├─ modelo/ → Butaca, Cliente, DatosCine, Entrada, Sala  
├─ persistencia/ → PersistenciaDatos.java  
└─ vista/ → Ventanas JavaFX (ButacaView, ConfirmacionView, LoginView, SalaView)

## Ejecución

1. Clonar el repositorio
2. Abrir el proyecto en un IDE compatible con Java y JavaFX (por ejemplo, Apache NetBeans, IntelliJ IDEA o Eclipse)
3. Ejecutar la clase principal de la aplicación
4. Utilizar la interfaz gráfica para interactuar con el sistema