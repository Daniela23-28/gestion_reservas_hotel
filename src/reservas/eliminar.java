/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reservas;

import conexion.conexion;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class eliminar {

    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Dato a eliminar
        int id = 4;

        // ✅ Instrucción SQL corregida
        String sql = "DELETE FROM reservas WHERE id_reserva = " + id;

        try {
            // Cargar el driver actualizado
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar eliminación
            int filasAfectadas = st.executeUpdate(sql);

            if (filasAfectadas > 0) {
                System.out.println("✅ reserva eliminada correctamente.");
            } else {
                System.out.println("⚠️ No se encontró una reserva con ese ID.");
            }

            // Mostrar registros restantes
            rs = st.executeQuery("SELECT * FROM reservas");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_reserva") + ": Cliente " +
                    rs.getInt("id_cliente") + " - Habitación " +
                    rs.getInt("id_habitacion") + " - " +
                    rs.getDate("fecha_entrada") + " a " +
                    rs.getDate("fecha_salida")
                );
            }

            // Cerrar recursos
            rs.close();
            st.close();
            cn.close();

        } catch (SQLException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

