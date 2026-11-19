<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Nuevo libro</title>
    </head>
    <body>

        <h1>Añadir nuevo libro</h1>

        <form action="${pageContext.request.contextPath}/libros" method="POST">

            <input type="hidden" name="accion" value="anadir">

            <label>Título:</label>
            <input type="text" name="titulo">
            <br><br>

            <label>Autor:</label>
            <input type="text" name="autor">
            <br><br>

            <label>Paginas:</label>
            <input type="number" name="paginas" step="1" min="1">
            <br><br>

            <label>Puntuacion:</label>
            <input type="number" name="puntuacion" step="any">
            <br><br>

            <input type="submit" value="Añadir">

        </form>

        <br>
        <a href="${pageContext.request.contextPath}/libros">Volver</a>

    </body>
</html>