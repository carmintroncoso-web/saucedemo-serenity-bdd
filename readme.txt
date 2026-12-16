EJERCICIO 1 | COMPRA EN SAUCEDEMO CON SERENITY BDD

Objetivo
Automatizar el flujo de compra de dos productos en SauceDemo con Serenity
BDD, Cucumber, Selenium WebDriver y Java. La prueba utiliza la cuenta
pública de demostración standard_user y datos sintéticos para el formulario.

Requisitos
- Git, JDK 17 o superior, Maven 3.9 o superior y Google Chrome.
- Acceso a GitHub, Maven Central y https://www.saucedemo.com/.

Ejecución local
1. Clona el repositorio y entra en la carpeta que contiene pom.xml:

   git clone https://github.com/carmintroncoso-web/saucedemo-serenity-bdd.git
   cd saucedemo-serenity-bdd

2. Comprueba el entorno con java -version y mvn -version.

3. Ejecuta:

   mvn clean verify

   En VS Code también puedes ejecutar clean y luego verify desde
   Maven → Lifecycle. Para ver el navegador durante la prueba, ejecuta
   mvn clean verify "-Dheadless.mode=false".

4. Confirma que la salida de Maven indique una prueba ejecutada y
   BUILD SUCCESS. El resumen de la prueba queda en target/failsafe-reports/.

Reporte y capturas
Abre target/site/serenity/index.html y selecciona el escenario «Comprar dos
productos con el usuario estándar». El reporte muestra los pasos ejecutados
y las capturas. Conserva toda la carpeta del reporte al compartirlo.

En PowerShell puedes abrirlo desde la raíz del proyecto:

   Start-Process .\target\site\serenity\index.html

Ejecución en GitHub Actions
1. Abre https://github.com/carmintroncoso-web/saucedemo-serenity-bdd/actions.
2. Selecciona el flujo «Compra SauceDemo con Serenity» y una ejecución exitosa.
3. Descarga el artefacto evidencia-serenity-saucedemo. Descomprime el archivo
   y abre index.html dentro de la carpeta del reporte de Serenity.

Archivos principales
- compra.feature: escenario de compra en Gherkin.
- CompraIT.java: suite JUnit que ejecuta Cucumber y activa el reporte.
- PasosCompra.java: definiciones de los pasos del escenario.
- PaginaSauceDemo.java: acciones y validaciones con Selenium WebDriver.
- serenity.conf: configuración del navegador y de las capturas.
- conclusiones.txt: resultado local, hallazgos y alcance de la prueba.