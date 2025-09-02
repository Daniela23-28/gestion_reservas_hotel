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

public class eliminar {

    public static void main(String[] args) {
        conexion con = new conexion();
        Connection cn;
        Statement st;
        ResultSet rs;

        // Dato a eliminar
        int id = 1;

        // Instrucción SQL
        String sql = "DELETE FROM clientes WHERE id_cliente = " + id;

        try {
            // Cargar el driver actualizado (opcional si ya está en classpath)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }

        try {
            cn = con.getConection();
            st = cn.createStatement();

            // Ejecutar eliminación
            st.executeUpdate(sql);

            // Mostrar registros restantes
            rs = st.executeQuery("SELECT * FROM clientes");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cliente") + ":" +
                    rs.getString("nombre") + "-" +
                    rs.getString("documento") + "-" +
                    rs.getString("correo") + "-" +
                    rs.getString("telefono")
                );
            }

            // Cerrar recursos (opcional pero recomendable)
            rs.close();
            st.close();
            cn.close();

        } catch (SQLException ex) {
            Logger.getLogger(eliminar.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
