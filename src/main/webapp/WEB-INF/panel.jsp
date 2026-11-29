<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html><html lang="es"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Panel | ContaPYME</title><link rel="stylesheet" href="${pageContext.request.contextPath}/estilos.css">
<header>ContaPYME</header><main>
<h1>Sesión iniciada</h1>
<p>Bienvenido, <strong>${sessionScope.usuario}</strong>.</p>
<form method="post" action="${pageContext.request.contextPath}/salir">
<input type="hidden" name="csrf" value="${csrf}">
<button>Cerrar sesión</button>
</form></main></html>
