/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package habitaciones;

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

        // Instrucciones SQL para insertar los datos 
        String sql1 = "INSERT INTO habitaciones (numero, tipo, precio_noche) VALUES " +
                      "('404', 'suite', '800.000')";

        String sql2 = "INSERT INTO habitaciones (numero, tipo, precio_noche) VALUES " +
                      "('104', 'individual', '200.000')";
        
        String sql3 = "INSERT INTO habitaciones (numero, tipo, precio_noche) VALUES" + 
                      "('207', 'doble', '400.000')";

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

            System.out.println("✅ habitaciones insertadas correctamente.\n");

            // Mostrar todos los registros de la tabla habitaciones
            rs = st.executeQuery("SELECT * FROM habitaciones");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_habitacion") + ": " +
                    rs.getString("numero") + " - " +
                    rs.getString("tipo") + " - " +
                    rs.getString("precio_noche")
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