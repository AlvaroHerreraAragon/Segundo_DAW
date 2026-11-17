<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Nueva película</title>
    </head>
    <body>

        <h1>Añadir nueva película</h1>

        <form action="${pageContext.request.contextPath}/peliculas" method="POST">

            <input type="hidden" name="accion" value="insertar">

            <label>Título:</label>
            <input type="text" name="nombre">
            <br><br>

            <label>Género:</label>
            <input type="text" name="genero">
            <br><br>

            <label>Duración:</label>
            <input type="number" name="duracion" step="1" min="1">
            <br><br>

            <label>Valoración:</label>
            <input type="number" name="valoracion" step="any">
            <br><br>

            <input type="submit" value="Guardar">

        </form>

        <br>
        <a href="${pageContext.request.contextPath}/peliculas">Volver al listado</a>

    </body>
</html>