<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Artista por Id</title>
</head>
<body>
    <h1>Detalle Artista</h1>
    <div class="artista">
        <h2>Nombre: ${artista.nombre}</h2>    
        <h2>Apellido: ${artista.apellido}</h2>
        <h2>Biografia: ${artista.biografia}</h2>
        <ul>
            <c:forEach var="canciones" items="${artista.canciones}">
                <li>
                    <a href="/canciones/detalle/${canciones.id}">${canciones.titulo}</a>
                </li>
            </c:forEach>
        </ul>
    </div>
    <button><a href="/artistas">Regresar</a></button>
    
</body>
</html>