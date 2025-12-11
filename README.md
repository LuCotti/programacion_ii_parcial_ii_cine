# Cine
### Desarrollar un sistema de venta de entradas para un cine que permita a los usuarios:
• Registrarse o iniciar sesión como cliente.  
• Ver las salas disponibles y su estado (butacas libres y ocupadas).  
• Comprar una entrada para una función seleccionada.  
• Persistir el estado del sistema (salas, butacas ocupadas y clientes) mediante serialización.

### Clases principales
Dominio:  
Cliente: nombre, email, contraseña.  
Butaca: número, fila, estado (ocupada/libre).  
Sala: número, película, matriz de butacas.  
Entrada: cliente, sala, butaca.  
Cine: contiene lista de salas y entradas.

### Persistencia:
PersistenciaDatos: métodos para guardar y cargar los objetos con serialización.

### Interfaz JavaFX
Pantalla de Login/Registro.  
Pantalla de selección de sala y película.  
Visualización de butacas (ocupadas/libres).  
Confirmación de compra.  
Opcional: resumen de entradas compradas.

### Persistencia
Al cerrar la aplicación, se guarda el estado del cine (cine.ser).  
Al iniciar, se recupera el estado si existe.

### Estructura de paquetes sugerida
cine/  
├─ modelo/ → Cliente, Sala, Butaca, Entrada, Cine  
├─ vista/ → Ventanas JavaFX (LoginView, SalaView, etc.)  
├─ controlador/ → Lógica de login, compra, navegación  
└─ persistencia/ → PersistenciaDatos.java

### Pasos del desarrollo
Modelar las clases del dominio.  
Diseñar la persistencia de estado del sistema.  
Implementar la lógica de negocio (compra, login).  
Desarrollar la GUI con JavaFX.  
Integrar todo usando MVC.