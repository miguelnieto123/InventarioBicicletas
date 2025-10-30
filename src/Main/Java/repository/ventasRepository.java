package repository;

import db.Conexion;
import java.sql.*;

public class VentasRepository {

    public boolean registrarVenta(int idBicicleta, int cantidad, double valorTotal) {
        String sql = "INSERT INTO ventas (idBicicleta, cantidadVendida, valorTotal) VALUES (?, ?, ?)";
        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idBicicleta);
            ps.setInt(2, cantidad);
            ps.setDouble(3, valorTotal);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error registrando venta: " + e.getMessage());
            return false;
        }
    }
}
