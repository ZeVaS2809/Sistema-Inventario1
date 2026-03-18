package com.inventario.dao;

import com.inventario.conexion.ConexionBD;
import com.inventario.modelo.Insumo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class InsumoDAO {

    // ==========================================
    // CREATE - Crear un nuevo insumo
    // ==========================================
    public String crearInsumo(String codigo, String nombre, String descripcion, 
                          String unidadMedida, int stockMinimo) {
    String resultado = "";
    Connection conexion = ConexionBD.obtenerConexion();
    
    if (conexion != null) {
        try {
            String sql = "INSERT INTO INSUMOS (ID_INSUMO, CODIGO_INSUMO, NOMBRE_INSUMO, " +
                        "DESCRIPCION, UNIDAD_MEDIDA, STOCK_MINIMO, ACTIVO) " +
                        "VALUES (SEQ_INSUMOS.NEXTVAL, ?, ?, ?, ?, ?, 'S')";
            
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setString(1, codigo);
            pstmt.setString(2, nombre);
            pstmt.setString(3, descripcion);
            pstmt.setString(4, unidadMedida);
            pstmt.setInt(5, stockMinimo);
            
            int filas = pstmt.executeUpdate();
            
            if (filas > 0) {
                resultado = "Insumo creado correctamente";
                System.out.println(resultado);
            }
            
            pstmt.close();
            
        } catch (Exception e) {
            // Verificar si es error de codigo duplicado
            if (e.getMessage().contains("PK_INSUMOS") || e.getMessage().contains("UQ_INSUMOS_CODIGO")) {
                resultado = "El codigo de insumo ya existe";
                System.out.println(resultado);
            } else {
                resultado = "Error: " + e.getMessage();
                System.err.println(resultado);
            }
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
    }
    
    return resultado;
}

    // ==========================================
    // READ - Obtener un insumo por ID
    // ==========================================
    public Insumo obtenerInsumo(int idInsumo) {
        Insumo insumo = null;
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_INSUMO, CODIGO_INSUMO, NOMBRE_INSUMO, DESCRIPCION, " +
                            "UNIDAD_MEDIDA, STOCK_MINIMO, ACTIVO FROM INSUMOS WHERE ID_INSUMO = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idInsumo);
                
                ResultSet rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    insumo = new Insumo();
                    insumo.setIdInsumo(rs.getInt("ID_INSUMO"));
                    insumo.setCodigoInsumo(rs.getString("CODIGO_INSUMO"));
                    insumo.setNombreInsumo(rs.getString("NOMBRE_INSUMO"));
                    insumo.setDescripcion(rs.getString("DESCRIPCION"));
                    insumo.setUnidadMedida(rs.getString("UNIDAD_MEDIDA"));
                    insumo.setStockMinimo(rs.getInt("STOCK_MINIMO"));
                    insumo.setActivo(rs.getString("ACTIVO"));
                    
                    System.out.println("Insumo obtenido: " + insumo.getNombreInsumo());
                } else {
                    System.out.println("Insumo no encontrado");
                }
                
                rs.close();
                pstmt.close();
                
            } catch (Exception e) {
                System.err.println("Error al obtener insumo: " + e.getMessage());
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return insumo;
    }

    // ==========================================
    // UPDATE - Actualizar un insumo (USAR CODIGO DIFERENTE)
    // ==========================================
    public String actualizarInsumo(int idInsumo, String codigo, String nombre, 
                                   String descripcion, String unidadMedida, int stockMinimo) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                // SOLO actualizar nombre, descripcion y stock (NO el código)
                String sql = "UPDATE INSUMOS SET NOMBRE_INSUMO = ?, " +
                            "DESCRIPCION = ?, UNIDAD_MEDIDA = ?, STOCK_MINIMO = ? " +
                            "WHERE ID_INSUMO = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setString(1, nombre);
                pstmt.setString(2, descripcion);
                pstmt.setString(3, unidadMedida);
                pstmt.setInt(4, stockMinimo);
                pstmt.setInt(5, idInsumo);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Insumo actualizado correctamente";
                    System.out.println(resultado);
                } else {
                    resultado = "Insumo no encontrado";
                    System.out.println(resultado);
                }
                
                pstmt.close();
                
            } catch (Exception e) {
                resultado = "Error: " + e.getMessage();
                System.err.println(resultado);
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return resultado;
    }

    // ==========================================
    // DELETE - Eliminar un insumo (lógico)
    // ==========================================
    public String eliminarInsumo(int idInsumo) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "UPDATE INSUMOS SET ACTIVO = 'N' WHERE ID_INSUMO = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idInsumo);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Insumo eliminado correctamente";
                    System.out.println("✓ " + resultado);
                } else {
                    resultado = "Insumo no encontrado";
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
    // READ ALL - Listar todos los insumos
    // ==========================================
    public List<Insumo> listarTodosLosInsumos() {
        List<Insumo> listaInsumos = new ArrayList<>();
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_INSUMO, CODIGO_INSUMO, NOMBRE_INSUMO, DESCRIPCION, " +
                            "UNIDAD_MEDIDA, STOCK_MINIMO, ACTIVO FROM INSUMOS WHERE ACTIVO = 'S'";
                
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    Insumo insumo = new Insumo();
                    insumo.setIdInsumo(rs.getInt("ID_INSUMO"));
                    insumo.setCodigoInsumo(rs.getString("CODIGO_INSUMO"));
                    insumo.setNombreInsumo(rs.getString("NOMBRE_INSUMO"));
                    insumo.setDescripcion(rs.getString("DESCRIPCION"));
                    insumo.setUnidadMedida(rs.getString("UNIDAD_MEDIDA"));
                    insumo.setStockMinimo(rs.getInt("STOCK_MINIMO"));
                    insumo.setActivo(rs.getString("ACTIVO"));
                    
                    listaInsumos.add(insumo);
                }
                
                rs.close();
                stmt.close();
                
                System.out.println("Se obtuvieron " + listaInsumos.size() + " insumos");
                
            } catch (Exception e) {
                System.err.println("Error al listar insumos: " + e.getMessage());
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return listaInsumos;
    }
}