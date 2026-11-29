<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" session="false" %>
<!doctype html><html lang="es"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Acceso | ContaPYME</title><link rel="stylesheet" href="${pageContext.request.contextPath}/estilos.css">
<header>ContaPYME</header><main>
<h1>${registro ? 'Crear una cuenta' : 'Iniciar sesión'}</h1>
<div class="aviso" role="status">${registrado ? 'Cuenta creada. Ya puedes iniciar sesión.' : ''}</div>
<div class="error" role="alert">${error}</div>
<form method="post" action="${pageContext.request.contextPath}/${registro ? 'registro' : 'ingreso'}">
<input type="hidden" name="csrf" value="${csrf}">
<label>Usuario<input name="usuario" required minlength="3" maxlength="32" pattern="[a-zA-Z0-9_.\-]{3,32}" autocomplete="username"></label>
<label>Contraseña<input name="clave" type="password" required minlength="${registro ? 8 : 1}" maxlength="128" autocomplete="${registro ? 'new-password' : 'current-password'}"></label>
<button>${registro ? 'Registrarme' : 'Ingresar'}</button>
</form>
<p><a href="${pageContext.request.contextPath}/${registro ? 'ingreso' : 'registro'}">${registro ? 'Volver a iniciar sesión' : 'Crear una cuenta'}</a></p>
</main></html>
