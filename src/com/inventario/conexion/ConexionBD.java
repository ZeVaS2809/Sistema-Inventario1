
//Para realizar la conexion se descargo la libreria ojbc17.jar
package com.inventario.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
    private static final String USUARIO = "CENTRALEQUIPOSBD";
    private static final String CLAVE = "Oracle123";

    public static Connection obtenerConexion() {
        Connection cn = null;
        try {
            cn = DriverManager.getConnection(URL, USUARIO, CLAVE);
        } catch (SQLException e) {
            System.out.println("ERROR DE CONEXION: " + e.getMessage());
        }
        return cn;
    }

    public static void cerrarConexion(Connection cn) {
        if (cn != null) {
            try {
                cn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar: " + e.getMessage());
            }
        }
    }
}