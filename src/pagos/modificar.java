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

public class modificar {

    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            // Usar driver moderno de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("❌ No se encontró el driver MySQL.");
            return;
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

           
            String sqlModificar = "UPDATE pagos SET monto = '200.000' WHERE id_pago = 5";
            int filas = st.executeUpdate(sqlModificar);

            if (filas > 0) {
                System.out.println("✅ Registro modificado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró el registro para modificar.");
            }

            // ✅ MOSTRAR registros actualizados
            rs = st.executeQuery("SELECT * FROM pagos");

            System.out.println("\n📋 Listado actualizado de pagos:");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_pago") + ": " +
                    rs.getInt("id_reserva") + " - " +
                    rs.getDouble("monto") + " - " +
                    rs.getDate("fecha_pago") + " - " +
                    rs.getString("metodo_pago")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, null, ex);
            System.out.println("❌ Error al modificar o consultar pagos.");
        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (cn != null) cn.close();
            } catch (SQLException ex) {
                Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}


