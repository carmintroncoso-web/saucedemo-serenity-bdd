EJERCICIO 1 | COMPRA EN SAUCEDEMO CON SERENITY BDD

Requisitos
- JDK 25, Maven 3.9+, Google Chrome y acceso a Internet.
- Comprueba java -version y mvn -version en una terminal.

Ejecución
1. Descomprime el ZIP o clona el repositorio público de la entrega.
2. Abre una terminal en la carpeta que contiene pom.xml.
3. Ejecuta mvn clean verify. Maven descarga las dependencias y Serenity
   inicia Chrome en modo headless.
4. Abre target/site/serenity/index.html. Selecciona el escenario
   «Comprar dos productos con el usuario estándar» para revisar sus pasos
   y las capturas. Conserva toda esa carpeta al compartir el reporte.
5. Para ver el navegador en tu equipo, ejecuta
   mvn clean verify "-Dheadless.mode=false"
6. Si falla el escenario, revisa también target/failsafe-reports/.

Archivos principales
- compra.feature: escenario Gherkin en español.
- CompraIT.java: suite que descubre el escenario y activa el reporte Serenity.
- PasosCompra.java: vincula los pasos del escenario con las acciones de la página.
- PaginaSauceDemo.java: localizadores, acciones y validaciones del flujo.
- serenity.conf: configuración de Chrome, URL y capturas.
- .github/workflows/serenity.yml: ejecución y publicación del reporte en Actions.

Publicación de la entrega
1. Crea en GitHub un repositorio público vacío.
2. En el directorio del proyecto ejecuta git init -b main, git add . y
   git commit -m "Automatizar compra SauceDemo con Serenity BDD".
3. Ejecuta git remote add origin seguido de la URL de tu repositorio
   y git push -u origin main.
4. Abre Actions y entra en la ejecución «Compra SauceDemo con Serenity».
   Descarga el artefacto evidencia-serenity-saucedemo y verifica el resultado
   antes de compartir los enlaces al repositorio y a la ejecución.

