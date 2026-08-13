🚀 TechSolutions ERP - Plataforma de Gestión Empresarial
Sistema web integral desarrollado para TechSolutions S.A., orientado a resolver los problemas operativos de las pequeñas y medianas empresas (pymes) peruanas: gestión de ventas, inventario, pagos en línea, reportes financieros seguros y control de cambios. El proyecto aplica una arquitectura moderna y robusta utilizando patrones de diseño para garantizar escalabilidad, seguridad y mantenibilidad.

📋 Tabla de Contenidos
Características Principales
Patrones de Diseño Implementados
Stack Tecnológico
Estructura del Proyecto
Guía de Instalación y Ejecución
Cuentas de Prueba (Roles)
Flujo de Uso Principal
✨ Características Principales
Dashboard Interactivo: Visualización en tiempo real de ventas, total de productos y alertas de stock bajo.
Gestión de Productos (CRUD): Alta, baja y modificación de productos con precio, stock actual y stock mínimo.
Gestión de Inventario: Visualización centralizada del estado del inventario con semáforos de alerta automática.
Pasarela de Pagos Integrada: Procesamiento de cobros múltiples (PayPal, Yape, Plin) con selección de estrategias de precios (Normal, VIP, Temporada).
Procesamiento de Pedidos: Registro automático de ventas con historial y capacidad de revertir operaciones erróneas (Deshacer).
Seguridad y Reportes: Generación de reportes financieros dinámicos protegidos por control de acceso basado en roles.
🧩 Patrones de Diseño Implementados
El núcleo del sistema se basa en los siguientes patrones de comportamiento y estructurales:

Adapter (Estructural): Integración de múltiples pasarelas de pago. Se crearon adaptadores (PayPalAdapter, YapeAdapter, PlinAdapter) que estandarizan la comunicación con el sistema.
Proxy (Estructural): Protección de los Reportes Financieros. El ReporteProxy valida el rol del usuario (Administrador/Gerente/Contador) antes de permitir el acceso al reporte real.
Observer (Comportamiento): Gestión de inventario. La clase Producto (Sujeto) notifica automáticamente a los observadores (Gerente/Compras) cuando el stock cae por debajo del mínimo.
Command y Memento (Comportamiento): Procesamiento de pedidos. Las ventas se encapsulan en comandos (ProcesarPedidoComando) que se guardan en un historial. Antes de ejecutarse, se guarda el estado en un PedidoMemento, permitiendo revertir la operación.
Strategy (Comportamiento): Políticas de precios. Permite cambiar dinámicamente el cálculo del total (Precio Estandar, Descuento VIP, Descuento Temporada) en tiempo de ejecución.
Iterator (Comportamiento): Catálogo de productos. Recorrido eficiente de colecciones de productos con soporte para filtros, ocultando la estructura interna de la base de datos al frontend.
🛠️ Stack Tecnológico
Backend: Java 17, Spring Boot 3.x
Frontend: HTML5, CSS3, JavaScript, Bootstrap 5
Arquitectura: MVC (Model-View-Controller), API REST
Gestión de Datos: Estado en memoria (Estructuras de datos en Spring Service) para demostración de patrones.
📂 Estructura del Proyecto
com.techsolutions.gestionpymes├── GestionPymesApplication.java       # Clase principal de Spring Boot├── config                             # Configuraciones generales├── controllers                        # Controladores REST (API endpoints)│   └── DemoController.java├── service                            # Lógica de negocio y estado en memoria│   └── GestionService.java├── clientes                           # Modelo de Clientes├── inventario                         # Patrón Observer (Producto, Observadores)├── pagos                              # Patrón Adapter (PayPal, Yape, Plin)├── pedidos                            # Patrones Command y Memento (Historial, Estados)├── precios                           # Patrón Strategy (Cálculo de Precios)├── reportes                           # Patrón Proxy (Control de Acceso)└── resources    └── static        └── index.html                 # Frontend SPA (HTML/JS/Bootstrap)
💻 Guía de Instalación y Ejecución
Requisitos previos:

JDK 17 o superior instalido.
IntelliJ IDEA (Community o Ultimate).
Navegador web moderno (Chrome, Edge, Firefox).
Pasos para ejecutar:

Clona o descarga el repositorio en tu máquina local.
Abre el proyecto en IntelliJ IDEA (File > Open y selecciona la carpeta del proyecto).
Espera a que Maven descargue las dependencias (indicador en la esquina inferior derecha).
Localiza la clase principal GestionPymesApplication.java.
Haz clic en el botón verde de Run (▶️) o presiona Shift + F10.
Una vez que la consola indique Started GestionPymesApplication in X seconds, abre tu navegador y ve a:
👉 http://localhost:8080/
🔐 Cuentas de Prueba (Roles)
El sistema incluye un login con control de roles. Puedes ingresar con cualquiera de los siguientes roles desde el menú desplegable del Login:

ADMINISTRADOR: Acceso total. Puede ver Reportes Financieros, gestionar todo, etc.
SUPERVISOR: Acceso a gestión operativa (no puede ver reportes financieros).
EMPLEADO: Acceso básico (no puede ver reportes financieros).
(La contraseña y usuario pueden ir en blanco o con el valor por defecto, ya que la validación en esta demostración depende del Rol seleccionado).

🔄 Flujo de Uso Principal
Para probar todas las funcionalidades del sistema, sigue este flujo:

Ingresa con el rol ADMINISTRADOR.
Ve a Productos: Agrega un producto nuevo o edita uno existente.
Ve a Pasarela de Pagos:
Selecciona un cliente y un producto.
Elige una Estrategia de Precio (ej. VIP para aplicar 15% de descuento).
Elige un Método de Pago (ej. Yape).
Haz clic en Cobrar.
Ve a Pedidos y Ventas: Verás la venta registrada en el historial. Haz clic en Deshacer Última Venta para probar la reversión (Memento).
Ve a Inventario: Verás cómo el stock del producto vendido bajó. Si vendiste mucho y bajó del mínimo, verás la alerta en rojo.
Ve a Reportes Financieros: Haz clic en Consultar Reporte. Al ser Administrador, verás el documento financiero actualizado con los ingresos de la venta que acabas de hacer.
Cierra sesión y vuelve a entrar como EMPLEADO. Ve a Reportes e intenta consultarlo; el sistema te bloqueará (Patrón Proxy).
