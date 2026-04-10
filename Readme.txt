================================================================
  PRUEBA TÉCNICA - AUTOMATIZACIÓN E2E OPENCART
  Candidato : Juan Almonacid
  Empresa   : Sofka Technologies
  Fecha     : Abril 2026
================================================================
 
DESCRIPCIÓN
-----------
Automatización funcional E2E del flujo de compra completo en la
plataforma OpenCart (http://opencart.abstracta.us/), implementada
con Serenity BDD bajo el patrón de diseño Screenplay.
 
El flujo automatizado cubre:
  1. Búsqueda y adición de un producto al carrito
  2. Apertura del carrito y navegación al Checkout
  3. Completar el Checkout como invitado (Guest Checkout)
     - Datos personales y de facturación
     - Selección de país y región (Colombia / Bogotá D.C.)
     - Método de envío y método de pago
  4. Confirmación de la orden: "Your order has been placed!"
 
 
TECNOLOGÍAS Y HERRAMIENTAS
---------------------------
  - Lenguaje        : Java 17
  - Framework       : Serenity BDD 4.0.15
  - Patrón          : Screenplay
  - Gestor          : Apache Maven
  - Navegador       : Google Chrome (v146) — gestionado vía WebDriver
  - Testing         : JUnit + Cucumber (Gherkin)
  - Reporte         : Serenity Reports (HTML interactivo)

PRE-REQUISITOS
--------------
Antes de ejecutar el proyecto asegúrese de tener instalado:

  1. Java 17 o superior
     Verificar: java -version

  2. Apache Maven 3.8 o superior
     Verificar: mvn -version
     Descarga : https://maven.apache.org/download.cgi

  3. Google Chrome actualizado
     El WebDriver se descarga automáticamente — no requiere
     instalación manual del chromedriver.

  4. Conexión a internet activa (para acceder a opencart.abstracta.us)

CONFIGURACIÓN DEL PROYECTO
---------------------------
  1. Clone el repositorio:
       git clone https://github.com/almonacid5510/PruebaTecnicaSofka.git

  2. Ingrese a la carpeta del proyecto:
       cd PruebaTecnicaSofka

  3. El archivo serenity.conf ya contiene la configuración necesaria
     para ignorar el certificado SSL del sitio (acceptInsecureCerts).
     No requiere configuración adicional.


INSTRUCCIONES DE EJECUCIÓN
----------------------------
Desde IntelliJ IDEA:

  1. Abra el proyecto en IntelliJ IDEA
  2. En el panel lateral derecho abra la pestaña "Maven"
  3. Expanda "Lifecycle"
  4. Haga doble clic en "verify"

  Alternativamente puede hacer clic derecho sobre RunnerIT.java
  y seleccionar "Run" para ejecutar sin generar reporte completo.


VISUALIZACIÓN DEL REPORTE
---------------------------
Una vez finalizada la ejecución, abra el reporte en su navegador:

  target/site/serenity/index.html

El reporte incluye:
  - Resumen de escenarios ejecutados (passed / failed)
  - Detalle paso a paso de cada escenario
  - Capturas de pantalla automáticas en cada paso
  - Duración de cada prueba

REPOSITORIO
-----------
  https://github.com/almonacid5510/PruebaTecnicaSofka

================================================================