package com.inventario.dao;

import com.inventario.conexion.ConexionBD;
import com.inventario.modelo.Servicio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAO {

    // ==========================================
    // CREATE - Crear un nuevo servicio
    // ==========================================
    public String crearServicio(String nombre, String descripcion) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "INSERT INTO SERVICIOS (ID_SERVICIO, NOMBRE_SERVICIO, DESCRIPCION, ACTIVO) " +
                            "VALUES (SEQ_SERVICIOS.NEXTVAL, ?, ?, 'S')";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setString(1, nombre);
                pstmt.setString(2, descripcion);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Servicio creado correctamente";
                    System.out.println("✓ " + resultado);
                }
                
                pstmt.close();
                
            } catch (Exception e) {
                resultado = "Error: " + e.getMessage();
                System.err.println("✗ " + resultado);
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return resultado;
    }

    // ==========================================
    // READ - Obtener un servicio por ID
    // ==========================================
    public Servicio obtenerServicio(int idServicio) {
        Servicio servicio = null;
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_SERVICIO, NOMBRE_SERVICIO, DESCRIPCION, ACTIVO " +
                            "FROM SERVICIOS WHERE ID_SERVICIO = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idServicio);
                
                ResultSet rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    servicio = new Servicio();
                    servicio.setIdServicio(rs.getInt("ID_SERVICIO"));
                    servicio.setNombreServicio(rs.getString("NOMBRE_SERVICIO"));
                    servicio.setDescripcion(rs.getString("DESCRIPCION"));
                    servicio.setActivo(rs.getString("ACTIVO"));
                    
                    System.out.println("✓ Servicio obtenido: " + servicio.getNombreServicio());
                } else {
                    System.out.println("⚠ Servicio no encontrado");
                }
                
                rs.close();
                pstmt.close();
                
            } catch (Exception e) {
                System.err.println("✗ Error al obtener servicio: " + e.getMessage());
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return servicio;
    }

    // ==========================================
    // UPDATE - Actualizar un servicio
    // ==========================================
    public String actualizarServicio(int idServicio, String nombre, String descripcion) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "UPDATE SERVICIOS SET NOMBRE_SERVICIO = ?, DESCRIPCION = ? " +
                            "WHERE ID_SERVICIO = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setString(1, nombre);
                pstmt.setString(2, descripcion);
                pstmt.setInt(3, idServicio);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Servicio actualizado correctamente";
                    System.out.println("✓ " + resultado);
                } else {
                    resultado = "Servicio no encontrado";
                    System.out.println("⚠ " + resultado);
                }
                
                pstmt.close();
                
            } catch (Exception e) {
                resultado = "Error: " + e.getMessage();
                System.err.println("✗ " + resultado);
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return resultado;
    }

    // ==========================================
    // DELETE - Eliminar un servicio (lógico)
    // ==========================================
    public String eliminarServicio(int idServicio) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "UPDATE SERVICIOS SET ACTIVO = 'N' WHERE ID_SERVICIO = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idServicio);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Servicio eliminado correctamente";
                    System.out.println("✓ " + resultado);
                } else {
                    resultado = "Servicio no encontrado";
                    System.out.println("⚠ " + resultado);
                }
                
                pstmt.close();
                
            } catch (Exception e) {
                resultado = "Error: " + e.getMessage();
                System.err.println("✗ " + resultado);
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return resultado;
    }

    // ==========================================
    // READ ALL - Listar todos los servicios
    // ==========================================
    public List<Servicio> listarTodosLosServicios() {
        List<Servicio> listaServicios = new ArrayList<>();
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_SERVICIO, NOMBRE_SERVICIO, DESCRIPCION, ACTIVO " +
                            "FROM SERVICIOS WHERE ACTIVO = 'S'";
                
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    Servicio servicio = new Servicio();
                    servicio.setIdServicio(rs.getInt("ID_SERVICIO"));
                    servicio.setNombreServicio(rs.getString("NOMBRE_SERVICIO"));
                    servicio.setDescripcion(rs.getString("DESCRIPCION"));
                    servicio.setActivo(rs.getString("ACTIVO"));
                    
                    listaServicios.add(servicio);
                }
                
                rs.close();
                stmt.close();
                
                System.out.println("Se obtuvieron " + listaServicios.size() + " servicios");
                
            } catch (Exception e) {
                System.err.println("Error al listar servicios: " + e.getMessage());
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return listaServicios;
    }
}