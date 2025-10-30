package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Bicicletas;

/**
 * Repositorio CRUD para la tabla bicicletas.
 */
public class BicicletasRepository {

    public void crearTablaSiNoExiste() {
        String sql = """
            CREATE TABLE IF NOT EXISTS bicicletas (
                id INT AUTO_INCREMENT PRIMARY KEY,
                marca VARCHAR(100) NOT NULL,
                modelo VARCHAR(100) NOT NULL,
                color VARCHAR(50),
                precio DOUBLE,
                estado VARCHAR(50),
                cantidad INT DEFAULT 0
            );
        """;
        try (Connection conn = Conexion.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("Error al crear la tabla: " + e.getMessage());
        }
    }

    public boolean agregar(Bicicletas b) {
        String sql = "INSERT INTO bicicletas (marca, modelo, color, precio, estado, cantidad) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.getMarca());
            ps.setString(2, b.getModelo());
            ps.setString(3, b.getColor());
            ps.setDouble(4, b.getPrecio());
            ps.setString(5, b.getEstado());
            ps.setInt(6, b.getCantidad());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) b.setId(rs.getInt(1));
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Error al agregar bicicleta: " + e.getMessage());
            return false;
        }
    }

    public List<Bicicletas> listarTodos() {
        List<Bicicletas> lista = new ArrayList<>();
        String sql = "SELECT * FROM bicicletas";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Bicicletas(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("color"),
                        rs.getDouble("precio"),
                        rs.getString("estado"),
                        rs.getInt("cantidad")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar bicicletas: " + e.getMessage());
        }
        return lista;
    }

    public boolean marcarComoVendida(int id, int cantidadVendida) {
        String sql = "UPDATE bicicletas SET cantidad = cantidad - ?, estado = 'vendida' WHERE id = ? AND cantidad >= ?";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, cantidadVendida);
            ps.setInt(2, id);
            ps.setInt(3, cantidadVendida);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al vender bicicleta: " + e.getMessage());
            return false;
        }
    }

    public int contarTotal() {
        String sql = "SELECT SUM(cantidad) AS total FROM bicicletas";
        try (Connection conn = Conexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("total");
        } catch (SQLException e) {
            System.err.println("Error al contar inventario: " + e.getMessage());
        }
        return 0;
    }

    public int contarDisponibles() {
        String sql = "SELECT SUM(cantidad) AS disponibles FROM bicicletas WHERE estado = 'disponible'";
        try (Connection conn = Conexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("disponibles");
        } catch (SQLException e) {
            System.err.println("Error al contar disponibles: " + e.getMessage());
        }
        return 0;
    }

    public int contarVendidas() {
        String sql = "SELECT COUNT(*) AS vendidas FROM bicicletas WHERE estado = 'vendida'";
        try (Connection conn = Conexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("vendidas");
        } catch (SQLException e) {
            System.err.println("Error al contar vendidas: " + e.getMessage());
        }
        return 0;
    }
}

