import java.sql.*;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "RIBERA";
        String password = "ribera";

        String sql = "INSERT INTO empleado2 (ID, NOMBRE, SALARIO) VALUES (?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Desactivar autocommit (inicio de transacción)
            conn.setAutoCommit(false);

            try {
                // Empleado 1
                ps.setInt(1, 7);
                ps.setString(2, "Alberto");
                ps.setDouble(3, 2000);
                ps.executeUpdate();

                // Empleado 2
                ps.setInt(1, 8);
                ps.setString(2, "Ana");
                ps.setDouble(3, 2500);
                ps.executeUpdate();

                // Empleado 3 (puedes forzar error para probar rollback)
                ps.setInt(1, 3);
                ps.setString(2, "Pedro");
                ps.setDouble(3, 3000);
                ps.executeUpdate();

                // Confirmar transacción
                conn.commit();
                System.out.println("Inserciones realizadas correctamente.");

            } catch (SQLException e) {
                // Revertir si algo falla
                conn.rollback();
                System.out.println("ERROR: " + e.getMessage());
                System.out.println("Se ha hecho rollback.");
            }

        } catch (SQLException e) {
            System.out.println("ERROR CONEXIÓN: " + e.getMessage());
        }
    }
}