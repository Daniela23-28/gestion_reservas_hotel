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

public class agregar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // ✅ SQL para insertar 3 reservas
        String sql1 = "INSERT INTO reservas (id_cliente, id_habitacion, fecha_entrada, fecha_salida) VALUES " +
                      "(5, 2, '2025-09-01', '2025-09-05')";
        
        String sql2 = "INSERT INTO reservas (id_cliente, id_habitacion, fecha_entrada, fecha_salida) VALUES " +
                      "(6, 3, '2025-09-10', '2025-09-15')";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar las 3 inserciones
            st.executeUpdate(sql1);
            st.executeUpdate(sql2);

            System.out.println("✅ Reservas insertadas correctamente.\n");

            // Mostrar todas las reservas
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
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}