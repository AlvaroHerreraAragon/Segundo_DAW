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
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author daw2
 */
@WebServlet("/libros")
public class LibrosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws ServletException, IOException {
        try {

            String accion = request.getParameter("accion");

            if ("nueva".equals(accion)) {
                request.getRequestDispatcher("nuevoLibro.jsp").forward(request, response);
                return;
            }
            
            if ("editar".equals(accion)) {
                request.getRequestDispatcher("editarLibro.jsp").forward(request, response);
                return;
            }

            var libros = Database.obtenerLibros();

            request.setAttribute("libros", libros);
            request.getRequestDispatcher("libros.jsp").forward(request, response);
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

            if ("anadir".equals(accion)) {

                String titulo = request.getParameter("titulo");
                String autor = request.getParameter("autor");
                String paginasTexto = request.getParameter("paginas");
                String puntuacionTexto = request.getParameter("puntuacion");

                if (titulo == null || titulo.isBlank()
                        || autor == null || autor.isBlank()
                        || paginasTexto == null || puntuacionTexto == null) {
                    response.sendError(400, "Todos los campos son obligatorios");
                    return;
                }

                int paginas = Integer.parseInt(paginasTexto);
                Double puntuacion = Double.valueOf(puntuacionTexto);

                if (paginas < 0 || puntuacion < 0 || puntuacion > 10) {
                    response.sendError(400, "El numero de paginas o la puntuacion son incorrectos");
                    return;
                }

                int resultado = Database.insertarLibro(titulo, autor, paginas, puntuacion);

                if (resultado == 0) {
                    response.sendError(500, "No se pudo insertar el libro");
                    return;
                }

                response.sendRedirect("libros");
                return;
            }

        } catch (NumberFormatException e) {
            response.sendError(400, "Error");
        } catch (SQLException ex) {
            Logger.getLogger(LibrosServlet.class.getName()).log(Level.SEVERE, null, ex);
            response.sendError(500, "Error al insertar el libro");
        }

    }

}
