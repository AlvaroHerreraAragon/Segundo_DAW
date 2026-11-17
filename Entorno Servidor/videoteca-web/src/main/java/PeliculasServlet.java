/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author daw2
 */
@WebServlet("/peliculas")
public class PeliculasServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        try {

            String accion = request.getParameter("accion");

            if ("nueva".equals(accion)) {
                request.getRequestDispatcher("nuevaPelicula.jsp").forward(request, response);
                return;
            }

            var peliculas = Database.obtenerPeliculas();
            var resumen = Database.obtenerResumenVideoteca();
            request.setAttribute("resumen", resumen);
            String editar = request.getParameter("editar");

            if (editar != null) {
                int id = Integer.parseInt(editar);
                Pelicula pelicula = Database.obtenerPeliculaID(id);
                request.setAttribute("pelicula", pelicula);
                request.getRequestDispatcher("peliculas.jsp").forward(request, response);
                return;
            }

            List<Pelicula> peliculasFiltradas = new ArrayList<>();
            String duracionMaxima = request.getParameter("duracionMaxima");

            String buscar = request.getParameter("buscarPeliculasTitulo");

            if (buscar != null) {
                peliculas = Database.buscarPeliculasTitulo(buscar);
                request.setAttribute("peliculas", peliculas);
                request.getRequestDispatcher("peliculas.jsp").forward(request, response);
                return;
            }

            if (duracionMaxima == null || duracionMaxima.isBlank()) {
                request.setAttribute("peliculas", peliculas);

            } else {
                double limite = Double.parseDouble(duracionMaxima);
                if (limite <= 0) {
                    response.sendError(400, "La duración máxima debe ser mayor que cero");
                    return;
                }
                for (Pelicula pelicula : peliculas) {
                    if (pelicula.getDuracion() <= limite) {
                        peliculasFiltradas.add(pelicula);
                    }
                }
                request.setAttribute("peliculas", peliculasFiltradas);
            }

            request.getRequestDispatcher("peliculas.jsp").forward(request, response);
        } catch (SQLException e) {
            log("Error al consultar peliculas", e);
            response.sendError(500, "No se pudieron cargar las peliculas");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {

        try {

            String accion = request.getParameter("accion");

            if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                int resultado = Database.borrarPelicula(id);

                if (resultado == 0) {
                    response.sendError(404, "No existe esa pelicula");
                    return;
                }
                response.sendRedirect("peliculas");
                return;
            }

            if ("insertar".equals(accion)) {

                String nombre = request.getParameter("nombre");
                String genero = request.getParameter("genero");
                String duracionTexto = request.getParameter("duracion");
                String valoracionTexto = request.getParameter("valoracion");

                if (nombre == null || nombre.isBlank()
                        || genero == null || genero.isBlank()
                        || duracionTexto == null || valoracionTexto == null) {
                    response.sendError(400, "Todos los campos son obligatorios");
                    return;
                }

                int duracion = Integer.parseInt(duracionTexto);
                double valoracion = Double.parseDouble(valoracionTexto);

                if (duracion < 20 || valoracion < 0 || valoracion > 10) {
                    response.sendError(400, "La duración o la valoración no son válidas");
                    return;
                }

                int resultado = Database.insertarPelicula(nombre, genero, duracion, valoracion);

                if (resultado == 0) {
                    response.sendError(500, "No se pudo insertar la película");
                    return;
                }

                response.sendRedirect("peliculas");
                return;
            }

            int id = Integer.parseInt(request.getParameter("id"));
            String nombre = request.getParameter("nombre");
            double duracion = Double.parseDouble(request.getParameter("duracion"));

            if (nombre == null || nombre.isBlank() || duracion <= 0) {
                response.sendError(400, "El ID, la duración y la valoración deben ser números válidos");
                return;
            }

            Database.actualizarPelicula(id, nombre, duracion);

            response.sendRedirect("peliculas");

        } catch (SQLException e) {
            log("Error al gestionar peliculas", e);
            response.sendError(500, "No se pudo gestionar la pelicula");

        } catch (NumberFormatException e) {
            response.sendError(400, "El ID y la duración deben ser números");
        }

    }
}
