
<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html lang="es">
    <head>
        <meta charset="UTF-8">
        <title>Catalogo de la biblioteca</title>
    </head>

    <body>

        <h1>Catalogo de la biblioteca</h1>

        <table border="1" cellpadding="8">

            <tr>
                <th>ID</th>
                <th>Título</th>
                <th>Autor</th>
                <th>Paginas</th>
                <th>Puntuacion</th>
                <th>Editar</th>
            </tr>

            <c:choose>
                <c:when test="${empty libros}">
                    <tr>
                        <td colspan="5">No hay libros</td>
                    </tr>
                </c:when>

                <c:otherwise>
                    <c:forEach var="libro" items="${libros}">
                        <tr>
                            <td><c:out value="${libro.id}"/></td>
                            <td><c:out value="${libro.titulo}"/></td>
                            <td><c:out value="${libro.autor}"/></td>
                            <td><c:out value="${libro.paginas}"/></td>
                            <td><c:out value="${libro.puntuacion}"/></td>
                            <td>
                                <a href="libros?accion=editar"${pelicula.id}">
                                    Editar
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>

        </table>

        <br>

        <a href="${pageContext.request.contextPath}/libros?accion=nueva">
            Nuevo libro
        </a>

        <p>Numero total de libros: ${libros.size()}</p>
    </body>
</html>
