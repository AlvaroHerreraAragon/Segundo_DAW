
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author daw2
 */
public class App {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Database.conectar()) {
            System.out.println("Conexión correcta");
        } catch (Exception e) {
            e.printStackTrace();
        }

        Database.crearTabla();
        
        Database.insertarProducto("Tubo de ensayo", "Vidrio", 2);
        Database.insertarProducto("Matraz", "Vidrio", 2);
        Database.insertarProducto("Probeta", "Vidrio", 0);
        Database.insertarProducto("Vaso de precipitados", "Vidrio", 8);
        Database.insertarProducto("Guantes", "Proteccion", 3);
        Database.insertarProducto("Gafas", "Proteccion", 4);
        Database.insertarProducto("Pantalla facial", "Proteccion", 12);
        
        List<Material> productos = Database.obtenerMateriales();
        for (Material m : productos) {
            System.out.println(m.getId() + " - " + m.getNombre() + " - " + m.getCategoria() + " - " + m.getCantidad());
        }
        System.out.println("Total: " + productos.size());

        System.out.println("Filas actualizadas: " + Database.actualizaMaterial(1,12));
         
        
        System.out.println("Filas eliminadas: " + Database.eliminarMaterial(2));
        
        Database.buscarMaterialCategoria("Vidrio");
        
        Database.valorPorCategoria(4, 2);
    }

}
