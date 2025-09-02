/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clientes;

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
            // Usar driver moderno
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, null, ex);    
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // ✅ MODIFICAR (ejemplo: modificar el cliente con id_cliente = 1)
            String sqlModificar = "UPDATE clientes SET nombre = 'Andres' WHERE id_cliente = 5";
            int filas = st.executeUpdate(sqlModificar);

            if (filas > 0) {
                System.out.println("✅ Registro modificado correctamente.");
            } else {
                System.out.println("⚠️ No se encontró el registro para modificar.");
            }

            // ✅ MOSTRAR los registros después de la modificación
            rs = st.executeQuery("SELECT * FROM clientes");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cliente") + ": " +
                    rs.getString("nombre") + " - " +
                    rs.getString("documento") + " - " +
                    rs.getString("correo") + " - " +
                    rs.getString("telefono")
                );
            }

        } catch (SQLException ex) {
            Logger.getLogger(modificar.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            // Cerrar recursos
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
