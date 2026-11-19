<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Editar Libro</title>
    </head>
    <body>

        <h1>Editar libro</h1>

        <form action="libros" method="POST">

            <input type="hidden" name="accion" value="editar">
            <input type="hidden" name="id" value="${libro.id}">

            <label>Título:</label>
            <input type="text" name="titulo" value="${libro.titulo}">

            <br><br>

            <label>Paginas:</label>
            <input type="number" step="any" name="paginas" value="${libro.paginas}">

            <br><br>

            <input type="submit" value="Actualizar libro">

        </form>

        <br>

        <a href="${pageContext.request.contextPath}/libros">Volver</a>

    </body>
</html>