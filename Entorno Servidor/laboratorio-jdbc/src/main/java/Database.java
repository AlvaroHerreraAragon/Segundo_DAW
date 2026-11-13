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

    private static final String URL = "jdbc:sqlite:laboratorio.db";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void crearTabla() {
        String sql = """
        CREATE TABLE IF NOT EXISTS material (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            nombre TEXT NOT NULL CHECK(trim(nombre) <> ''),
            categoria TEXT NOT NULL CHECK(trim(categoria) <> ''),
            cantidad INTEGER NOT NULL CHECK(cantidad >= 0)
        )
        """;

        try (Connection con = conectar(); var st = con.createStatement()) {
            st.execute(sql);
        } catch (SQLException e) {
            throw new RuntimeException("No se pudo crear la tabla", e);
        }

    }

    public static int insertarProducto(String nombre, String categoria, int cantidad)
            throws SQLException {
        if (nombre == null || nombre.isBlank()
                || categoria == null || categoria.isBlank()
                || cantidad < 0) {
            throw new IllegalArgumentException("Datos del producto no válidos");
        }
        String sql = "INSERT INTO material(nombre, categoria, cantidad) VALUES (?, ?, ?)";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre.trim());
            ps.setString(2, categoria.trim());
            ps.setInt(3, cantidad);
            return ps.executeUpdate();
        }
    }

    public static List<Material> obtenerMateriales() throws SQLException {
        List<Material> materiales = new ArrayList<>();
        String sql = "SELECT id, nombre, categoria, cantidad FROM material ORDER BY id";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Material p = new Material(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("categoria"), rs.getInt("cantidad"));
                materiales.add(p);
            }
        }
        return materiales;
    }

    public static int actualizaMaterial(int id, int cantidad) throws SQLException {
        if (id <= 0 || cantidad <= 0) {
            throw new IllegalArgumentException("Datos no válidos");
        }
        String sql = "UPDATE material SET cantidad = ? WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, id);
            return ps.executeUpdate();
        }
    }

    public static int eliminarMaterial(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser positivo");
        }
        String sql = "DELETE FROM material WHERE id = ?";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    public static void buscarMaterialCategoria(String categoria) throws SQLException {
        String sql = "SELECT nombre FROM material WHERE categoria LIKE ?"
                + "ORDER BY nombre ASC";

        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Texto invalido o vacio");
        }

        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + categoria + "%");
            ResultSet rs = ps.executeQuery();

            int totalMaterialCategoria = 0;
            while (rs.next()) {
                System.out.println("Nombre: " + rs.getString("nombre"));
                totalMaterialCategoria++;
            }

            if (totalMaterialCategoria > 0) {
                System.out.println("Total: " + totalMaterialCategoria + " materiales");
            } else {
                System.out.println("No se encontraron materiales con esa categoria");
            }
        }
    }

    public static void valorPorCategoria(int maxUnidades, int minUnidades) throws SQLException {
        String sql = "SELECT categoria, COUNT(*) AS numMateriales, SUM(cantidad) AS unidadesTotales FROM material "
                + "WHERE cantidad <= ? AND cantidad >= ? "
                + "GROUP BY categoria HAVING SUM(cantidad * cantidad)"
                + "ORDER BY numMateriales DESC, categoria ASC";
        try (Connection con = conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, maxUnidades);
            ps.setInt(2, minUnidades);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println("Categoria: " + rs.getString("categoria"));
                    System.out.println("Número de materiales: " + rs.getInt("numMateriales"));
                    System.out.println("Unidades totales: " + rs.getInt("unidadesTotales"));
                }
            }
        }
    }

}
