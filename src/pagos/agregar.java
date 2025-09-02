/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pagos;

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

        // Inserciones corregidas (fechas en formato correcto, monto numérico)
        String sql1 = "INSERT INTO pagos (id_reserva, monto, fecha_pago, metodo_pago) VALUES " +
                      "(4, 800000.00, '2025-09-14', 'efectivo')";

        String sql2 = "INSERT INTO pagos (id_reserva, monto, fecha_pago, metodo_pago) VALUES " +
                      "(5, 500000.00, '2025-09-22', 'tarjeta')";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar inserciones
            st.executeUpdate(sql1);
            st.executeUpdate(sql2);

            System.out.println("✅ Pagos insertados correctamente.\n");

            // Mostrar todos los registros
            rs = st.executeQuery("SELECT * FROM pagos");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_pago") + ": " +
                    rs.getInt("id_reserva") + " - " +
                    rs.getDouble("monto") + " - " +
                    rs.getDate("fecha_pago") + " - " +
                    rs.getString("metodo_pago")
                );
            }

            // Cerrar conexiones
            rs.close();
            st.close();
            cn.close();

        } catch (SQLException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}