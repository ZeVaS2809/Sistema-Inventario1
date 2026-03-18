package com.inventario.dao;

import com.inventario.conexion.ConexionBD;
import com.inventario.modelo.Lote;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class LoteDAO {

    // ==========================================
    // CREATE - Crear un nuevo lote
    // ==========================================
    public String crearLote(int idInsumo, String numeroLote, Date fechaIngreso, 
                           Date fechaVencimiento, int cantidadInicial) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "INSERT INTO LOTES (ID_LOTE, ID_INSUMO, NUMERO_LOTE, " +
                            "FECHA_INGRESO, FECHA_VENCIMIENTO, CANTIDAD_INICIAL, " +
                            "CANTIDAD_DISPONIBLE, ESTADO_LOTE) " +
                            "VALUES (SEQ_LOTES.NEXTVAL, ?, ?, ?, ?, ?, ?, 'DISPONIBLE')";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idInsumo);
                pstmt.setString(2, numeroLote);
                pstmt.setDate(3, fechaIngreso);
                pstmt.setDate(4, fechaVencimiento);
                pstmt.setInt(5, cantidadInicial);
                pstmt.setInt(6, cantidadInicial);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Lote creado correctamente";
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
    // READ - Obtener un lote por ID
    // ==========================================
    public Lote obtenerLote(int idLote) {
        Lote lote = null;
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_LOTE, ID_INSUMO, NUMERO_LOTE, FECHA_INGRESO, " +
                            "FECHA_VENCIMIENTO, CANTIDAD_INICIAL, CANTIDAD_DISPONIBLE, " +
                            "ESTADO_LOTE FROM LOTES WHERE ID_LOTE = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idLote);
                
                ResultSet rs = pstmt.executeQuery();
                
                if (rs.next()) {
                    lote = new Lote();
                    lote.setIdLote(rs.getInt("ID_LOTE"));
                    lote.setIdInsumo(rs.getInt("ID_INSUMO"));
                    lote.setNumeroLote(rs.getString("NUMERO_LOTE"));
                    lote.setFechaIngreso(rs.getDate("FECHA_INGRESO"));
                    lote.setFechaVencimiento(rs.getDate("FECHA_VENCIMIENTO"));
                    lote.setCantidadInicial(rs.getInt("CANTIDAD_INICIAL"));
                    lote.setCantidadDisponible(rs.getInt("CANTIDAD_DISPONIBLE"));
                    lote.setEstadoLote(rs.getString("ESTADO_LOTE"));
                    
                    System.out.println("Lote obtenido: " + lote.getNumeroLote());
                } else {
                    System.out.println("Lote no encontrado");
                }
                
                rs.close();
                pstmt.close();
                
            } catch (Exception e) {
                System.err.println("Error al obtener lote: " + e.getMessage());
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return lote;
    }

    // ==========================================
    // UPDATE - Actualizar un lote
    // ==========================================
    public String actualizarLote(int idLote, int cantidadDisponible) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "UPDATE LOTES SET CANTIDAD_DISPONIBLE = ? WHERE ID_LOTE = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, cantidadDisponible);
                pstmt.setInt(2, idLote);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Lote actualizado correctamente";
                    System.out.println(resultado);
                } else {
                    resultado = "Lote no encontrado";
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
    // DELETE - Marcar lote como vencido
    // ==========================================
    public String marcarLoteVencido(int idLote) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "UPDATE LOTES SET ESTADO_LOTE = 'VENCIDO' WHERE ID_LOTE = ?";
                
                PreparedStatement pstmt = conexion.prepareStatement(sql);
                pstmt.setInt(1, idLote);
                
                int filas = pstmt.executeUpdate();
                
                if (filas > 0) {
                    resultado = "Lote marcado como vencido";
                    System.out.println(resultado);
                } else {
                    resultado = "Lote no encontrado";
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
    // READ ALL - Listar todos los lotes
    // ==========================================
    public List<Lote> listarTodosLosLotes() {
        List<Lote> listaLotes = new ArrayList<>();
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_LOTE, ID_INSUMO, NUMERO_LOTE, FECHA_INGRESO, " +
                            "FECHA_VENCIMIENTO, CANTIDAD_INICIAL, CANTIDAD_DISPONIBLE, " +
                            "ESTADO_LOTE FROM LOTES WHERE ESTADO_LOTE IN ('DISPONIBLE', 'AGOTADO')";
                
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    Lote lote = new Lote();
                    lote.setIdLote(rs.getInt("ID_LOTE"));
                    lote.setIdInsumo(rs.getInt("ID_INSUMO"));
                    lote.setNumeroLote(rs.getString("NUMERO_LOTE"));
                    lote.setFechaIngreso(rs.getDate("FECHA_INGRESO"));
                    lote.setFechaVencimiento(rs.getDate("FECHA_VENCIMIENTO"));
                    lote.setCantidadInicial(rs.getInt("CANTIDAD_INICIAL"));
                    lote.setCantidadDisponible(rs.getInt("CANTIDAD_DISPONIBLE"));
                    lote.setEstadoLote(rs.getString("ESTADO_LOTE"));
                    
                    listaLotes.add(lote);
                }
                
                rs.close();
                stmt.close();
                
                System.out.println("Se obtuvieron " + listaLotes.size() + " lotes");
                
            } catch (Exception e) {
                System.err.println("Error al listar lotes: " + e.getMessage());
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return listaLotes;
    }
}