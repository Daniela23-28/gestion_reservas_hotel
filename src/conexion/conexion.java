/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {

    private Connection con;

    public conexion() {
        try {
            // Usar el driver moderno
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Conectarse a la base de datos con zona horaria y sin SSL
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestion_reservas_hotel?useSSL=false&serverTimezone=UTC",
                "root",
                "blink012528"
            );

            System.out.println("✅ Conexión exitosa a la base de datos");

        } catch (ClassNotFoundException | SQLException e) {
            // Mostrar el mensaje real del error
            System.out.println("❌ Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    public Connection getConection() {
        return con;
    }
}
