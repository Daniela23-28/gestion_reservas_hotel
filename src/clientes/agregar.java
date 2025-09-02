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

public class agregar {
    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Instrucciones SQL para insertar dos clientes
        String sql1 = "INSERT INTO clientes (nombre, documento, correo, telefono) VALUES " +
                      "('Julian', '13424388773', 'jul4234@gmail.com', '33345542316')";

        String sql2 = "INSERT INTO clientes (nombre, documento, correo, telefono) VALUES " +
                      "('Maria', '10824388773', 'mari234@gmail.com', '3225542316')";
        
        String sql3 = "INSERT INTO clientes (nombre, documento, correo, telefono) VALUES" + 
                      "('Juliana', '109366322', 'juliana2377734@gmail.com', '32345332345')";

        try {
            // Usar el driver moderno de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar todas inserciones
            st.executeUpdate(sql1);
            st.executeUpdate(sql2);
            st.executeUpdate(sql3);

            System.out.println("✅ Clientes insertados correctamente.\n");

            // Mostrar todos los registros de la tabla clientes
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

            // Cerrar recursos
            rs.close();
            st.close();
            cn.close();

        } catch (SQLException ex) {
            Logger.getLogger(agregar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}