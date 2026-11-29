# ContaPYME Acceso web en Java

Evidencia GA7-220501096-AA5-EV03 · Laura Vanessa Herrera Cortes

1. Ejecuta base_datos/acceso.sql en MySQL Workbench. El módulo usa una base propia contapyme_acceso.
2. Abre la carpeta que contiene pom.xml en VS Code. Con Maven y un JDK de versión 21 o posterior disponibles, ejecuta mvn clean package.
3. Copia target/contapyme.war a la carpeta webapps de Tomcat 10.1.
4. Abre una terminal PowerShell. Si Java solo funciona en el perfil JavaSE de VS Code, configura JAVA_HOME con la ruta de tu JDK para esta terminal. Configura la contraseña de MySQL e inicia Tomcat desde esa misma terminal:

```powershell
$clave = Read-Host "Contraseña MySQL" -AsSecureString
$env:MYSQL_PASSWORD = [System.Net.NetworkCredential]::new("", $clave).Password
& "C:\ruta\apache-tomcat\bin\catalina.bat" run
```

El puerto MySQL predeterminado es 3307 y el usuario es root. Si tu configuración es diferente, define MYSQL_URL y MYSQL_USER antes de iniciar Tomcat.

Abre http://localhost:8080/contapyme/. Registra una cuenta de prueba, intenta iniciar sesión con una contraseña equivocada y luego con la correcta. El panel requiere sesión y permite cerrarla.

Para el informe, captura el formulario de registro, la confirmación de cuenta, el inicio de sesión, el error de autenticación y el panel. En VS Code captura Conexion.java, UsuarioDAO.java y el doPost de AccesoServlet.java. Tras publicar el código, escribe la URL real en ENLACE_REPOSITORIO.txt. Si la revisión es remota, el instructor necesita además la URL del servicio desplegado y una cuenta de prueba.
