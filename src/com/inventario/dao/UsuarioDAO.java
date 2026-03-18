package com.inventario.dao;

import com.inventario.conexion.ConexionBD;
import com.inventario.modelo.Usuario;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ==========================================
    // CREATE - Insertar directamente
public String crearUsuario(String nombre, String apellido, String cargo, String correo) {
    String resultado = "";
    Connection conexion = ConexionBD.obtenerConexion();
    
    if (conexion != null) {
        try {
            // Cambiar a Statement normal, no CallableStatement
            String sql = "INSERT INTO USUARIOS (ID_USUARIO, NOMBRE_USUARIO, APELLIDO_USUARIO, " +
                        "CARGO, CORREO, ACTIVO) VALUES (SEQ_USUARIOS.NEXTVAL, ?, ?, ?, ?, 'S')";
            
            java.sql.PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setString(1, nombre);
            pstmt.setString(2, apellido);
            pstmt.setString(3, cargo);
            pstmt.setString(4, correo);
            
            int filas = pstmt.executeUpdate();
            
            if (filas > 0) {
                resultado = "Usuario creado correctamente";
                System.out.println(resultado);
            }
            
            pstmt.close();
            
        } catch (Exception e) {
            resultado = "Error: " + e.getMessage();
            System.err.println(resultado);
            e.printStackTrace();
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
    }
    
    return resultado;
}

    // ==========================================
    // READ - Obtener un usuario por ID (SP existente)
    // ==========================================
    public Usuario obtenerUsuario(int idUsuario) {
        Usuario usuario = null;
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "{ call SP_CONSULTAR_USUARIO(?, ?, ?, ?, ?, ?) }";
                CallableStatement cstmt = conexion.prepareCall(sql);
                
                // Parámetro de entrada
                cstmt.setInt(1, idUsuario);
                
                // Parámetros de salida
                cstmt.registerOutParameter(2, Types.VARCHAR);  // NOMBRE
                cstmt.registerOutParameter(3, Types.VARCHAR);  // APELLIDO
                cstmt.registerOutParameter(4, Types.VARCHAR);  // CARGO
                cstmt.registerOutParameter(5, Types.VARCHAR);  // CORREO
                cstmt.registerOutParameter(6, Types.CHAR);     // ACTIVO
                
                // Ejecutar
                cstmt.execute();
                
                // Obtener valores
                String nombre = cstmt.getString(2);
                
                if (nombre != null) {
                    usuario = new Usuario();
                    usuario.setIdUsuario(idUsuario);
                    usuario.setNombreUsuario(nombre);
                    usuario.setApellidoUsuario(cstmt.getString(3));
                    usuario.setCargo(cstmt.getString(4));
                    usuario.setCorreo(cstmt.getString(5));
                    usuario.setActivo(cstmt.getString(6));
                    
                    System.out.println("Usuario obtenido: " + usuario.getNombreUsuario());
                } else {
                    System.out.println("Usuario no encontrado");
                }
                
                cstmt.close();
                
            } catch (Exception e) {
                System.err.println("Error al obtener usuario: " + e.getMessage());
                e.printStackTrace();
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return usuario;
    }

    // ==========================================
    // UPDATE - Actualizar un usuario (SP existente)
    // ==========================================
    public String actualizarUsuario(int idUsuario, String nombre, String apellido, 
                                    String cargo, String correo) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "{ call SP_ACTUALIZAR_USUARIO(?, ?, ?, ?, ?, ?) }";
                CallableStatement cstmt = conexion.prepareCall(sql);
                
                // Parámetros de entrada
                cstmt.setInt(1, idUsuario);
                cstmt.setString(2, nombre);
                cstmt.setString(3, apellido);
                cstmt.setString(4, cargo);
                cstmt.setString(5, correo);
                cstmt.setString(6, "S");
                
                // Ejecutar
                cstmt.execute();
                
                resultado = "Usuario actualizado correctamente";
                System.out.println(resultado);
                
                cstmt.close();
                
            } catch (Exception e) {
                resultado = "Error: " + e.getMessage();
                System.err.println(resultado);
                e.printStackTrace();
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return resultado;
    }

    // ==========================================
    // DELETE - Eliminar un usuario (SP existente)
    // ==========================================
    public String eliminarUsuario(int idUsuario) {
        String resultado = "";
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "{ call SP_ELIMINAR_LOGICO_USUARIO(?) }";
                CallableStatement cstmt = conexion.prepareCall(sql);
                
                // Parámetro de entrada
                cstmt.setInt(1, idUsuario);
                
                // Ejecutar
                cstmt.execute();
                
                resultado = "Usuario eliminado correctamente";
                System.out.println(resultado);
                
                cstmt.close();
                
            } catch (Exception e) {
                resultado = "Error: " + e.getMessage();
                System.err.println(resultado);
                e.printStackTrace();
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return resultado;
    }

    // ==========================================
    // READ ALL - Listar todos los usuarios
    // ==========================================
    public List<Usuario> listarTodosLosUsuarios() {
        List<Usuario> listaUsuarios = new ArrayList<>();
        Connection conexion = ConexionBD.obtenerConexion();
        
        if (conexion != null) {
            try {
                String sql = "SELECT ID_USUARIO, NOMBRE_USUARIO, APELLIDO_USUARIO, " +
                            "CARGO, CORREO, ACTIVO FROM USUARIOS WHERE ACTIVO = 'S'";
                
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(sql);
                
                while (rs.next()) {
                    Usuario usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt("ID_USUARIO"));
                    usuario.setNombreUsuario(rs.getString("NOMBRE_USUARIO"));
                    usuario.setApellidoUsuario(rs.getString("APELLIDO_USUARIO"));
                    usuario.setCargo(rs.getString("CARGO"));
                    usuario.setCorreo(rs.getString("CORREO"));
                    usuario.setActivo(rs.getString("ACTIVO"));
                    
                    listaUsuarios.add(usuario);
                }
                
                rs.close();
                stmt.close();
                
                System.out.println("Se obtuvieron " + listaUsuarios.size() + " usuarios");
                
            } catch (Exception e) {
                System.err.println("Error al listar usuarios: " + e.getMessage());
                e.printStackTrace();
            } finally {
                ConexionBD.cerrarConexion(conexion);
            }
        }
        
        return listaUsuarios;
    }
}