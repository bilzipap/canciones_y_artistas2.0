<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Artistas</title>
    </head>
    <body>
        <h1>Canciones</h1>
        <div class="Artistas">
            <c:forEach var="artista" items="${listaArtistas}">
                <ul>
                    <li>
                        <h2>Nombre: ${artista.nombre}</h2>
                        <h2>Apellido: ${artista.apellido}</h2>
                    </li>
                </ul>
                <button><a href="/artistas/detalle/${artista.id}">
                    Detalle
                </a></button> 
            </c:forEach>
        </div>
        <button>
            <a href="/canciones">Ver Canciones</a>
        </button>
        <button>
            <a href="/artistas/formulario/agregar/0">Agregar Nuevo Artista</a>
        </button>
    </body>
</html>