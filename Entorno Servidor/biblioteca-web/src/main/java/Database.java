/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author daw2
 */
public class Database {

    private static final String RUTA = System.getProperty("user.home") + "\\Desktop\\dwes\\biblioteca_simulacro.db";
    private static final String URL = "jdbc:sqlite:" + RUTA;

    public static Connection conectar() throws SQLException {
        if (!new java.io.File(RUTA).isFile()) {
            throw new SQLException("No existe la base: " + RUTA);
        }
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Falta el driver SQLite", e);
        }
        return DriverManager.getConnection(URL);
    }

    public static List<Libro> obtenerLibros() throws SQLException {
        List<Libro> libros = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, paginas, puntuacion FROM libro ORDER BY id";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Libro libro = new Libro(rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("autor"),
                        rs.getInt("paginas"),
                        rs.getDouble("puntuacion"));
                libros.add(libro);
            }
        }
        return libros;
    }

    public static int insertarLibro(String titulo, String autor, int paginas, double puntuacion) throws SQLException {
        String sql = "INSERT INTO libro (titulo, autor, paginas, puntuacion) VALUES (?, ?, ?, ?)";

        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.setInt(3, paginas);
            ps.setDouble(4, puntuacion);

            return ps.executeUpdate();
        }
    }

    public static int editarLibro(int id, String titulo, int paginas)
            throws SQLException {

        if (id <= 0 || titulo == null || titulo.isBlank() || paginas <= 0) {
            throw new IllegalArgumentException("Datos no válidos");
        }

        String sql = "UPDATE libro SET titulo = ?, paginas = ? WHERE id = ?";

        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, titulo);
            ps.setDouble(2, paginas);
            ps.setInt(3, id);

            return ps.executeUpdate();
        }
    }

    public static Libro obtenerLibroID(int id) throws SQLException {
        String sql = "SELECT id, titulo, autor, paginas, puntuacion FROM libro WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int idLibro = rs.getInt("id");
                String titulo = rs.getString("titulo");
                String autor = rs.getString("autor");
                int paginas = rs.getInt("paginas");
                Double puntuacion = rs.getDouble("puntuacion");

                Libro libro = new Libro(idLibro, titulo, autor, paginas, puntuacion);
                return libro;
            }
        }
        return null;
    }
}
