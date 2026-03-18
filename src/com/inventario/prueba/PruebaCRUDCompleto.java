package com.inventario.prueba;

import com.inventario.dao.InsumoDAO;
import com.inventario.dao.ServicioDAO;
import com.inventario.dao.LoteDAO;
import com.inventario.dao.UsuarioDAO;
import com.inventario.modelo.Insumo;
import com.inventario.modelo.Servicio;
import com.inventario.modelo.Lote;
import com.inventario.modelo.Usuario;
import java.sql.Date;
import java.util.List;

public class PruebaCRUDCompleto {

    public static void main(String[] args) {
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  PRUEBA CRUD COMPLETO - 50% DEL PROYECTO");
        System.out.println("=".repeat(60));
        
        // ============================================
        // USUARIOS
        // ============================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  USUARIOS");
        System.out.println("=".repeat(60));
        
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        
        System.out.println("\n1. CREANDO USUARIO...");
        usuarioDAO.crearUsuario("Maria", "Rodriguez", "Enfermera", "maria.rodriguez2024@hospital.cr");
        
        System.out.println("\n2. OBTENIENDO USUARIO (ID=1)...");
        Usuario usuario = usuarioDAO.obtenerUsuario(1);
        if (usuario != null) {
            System.out.println("   ID: " + usuario.getIdUsuario() + " | " + usuario.getNombreUsuario() + 
                             " | " + usuario.getCargo());
        }
        
        System.out.println("\n3. LISTANDO USUARIOS...");
        List<Usuario> usuarios = usuarioDAO.listarTodosLosUsuarios();
        System.out.println("   Total: " + usuarios.size());
        for (Usuario u : usuarios) {
            System.out.println("   - " + u.getNombreUsuario() + " | " + u.getCargo());
        }
        
        // ============================================
        // INSUMOS
        // ============================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  INSUMOS");
        System.out.println("=".repeat(60));
        
        InsumoDAO insumoDAO = new InsumoDAO();
        
        System.out.println("\n1. CREANDO INSUMO...");
        insumoDAO.crearInsumo("INSU-MASCARAS-2024", "MASCARILLAS QUIRURGICAS", 
                             "Mascarillas de proteccion", "CAJA", 100);
        
        System.out.println("\n2. OBTENIENDO INSUMO (ID=1)...");
        Insumo insumo = insumoDAO.obtenerInsumo(1);
        if (insumo != null) {
            System.out.println("   ID: " + insumo.getIdInsumo() + " | " + insumo.getNombreInsumo() + 
                             " | Stock min: " + insumo.getStockMinimo());
        }
        
        System.out.println("\n3. LISTANDO INSUMOS...");
        List<Insumo> insumos = insumoDAO.listarTodosLosInsumos();
        System.out.println("   Total: " + insumos.size());
        for (int i = 0; i < Math.min(5, insumos.size()); i++) {
            Insumo ins = insumos.get(i);
            System.out.println("   - " + ins.getCodigoInsumo() + " | " + ins.getNombreInsumo());
        }
        if (insumos.size() > 5) {
            System.out.println("   ... y " + (insumos.size() - 5) + " mas");
        }
        
        System.out.println("\n4. ACTUALIZANDO INSUMO (ID=1)...");
        insumoDAO.actualizarInsumo(1, "", "JABON PASTILLA PREMIUM", 
                                   "Jabon de uso hospitalario premium", "UNIDAD", 35);
        
        // ============================================
        // SERVICIOS
        // ============================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  SERVICIOS");
        System.out.println("=".repeat(60));
        
        ServicioDAO servicioDAO = new ServicioDAO();
        
        System.out.println("\n1. CREANDO SERVICIO...");
        servicioDAO.crearServicio("PEDIATRIA_2024", "Servicio de pediatria general");
        
        System.out.println("\n2. OBTENIENDO SERVICIO (ID=1)...");
        Servicio servicio = servicioDAO.obtenerServicio(1);
        if (servicio != null) {
            System.out.println("   ID: " + servicio.getIdServicio() + " | " + servicio.getNombreServicio());
        }
        
        System.out.println("\n3. LISTANDO SERVICIOS...");
        List<Servicio> servicios = servicioDAO.listarTodosLosServicios();
        System.out.println("   Total: " + servicios.size());
        for (int i = 0; i < Math.min(3, servicios.size()); i++) {
            System.out.println("   - " + servicios.get(i).getNombreServicio());
        }
        if (servicios.size() > 3) {
            System.out.println("   ... y " + (servicios.size() - 3) + " mas");
        }
        
        // ============================================
        // LOTES
        // ============================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  LOTES");
        System.out.println("=".repeat(60));
        
        LoteDAO loteDAO = new LoteDAO();
        
        System.out.println("\n1. CREANDO LOTE...");
        Date fechaIngreso = new Date(System.currentTimeMillis());
        Date fechaVencimiento = new Date(System.currentTimeMillis() + (365L * 24 * 60 * 60 * 1000));
        loteDAO.crearLote(1, "LOTE-JABON-2024", fechaIngreso, fechaVencimiento, 500);
        
        System.out.println("\n2. OBTENIENDO LOTE (ID=1)...");
        Lote lote = loteDAO.obtenerLote(1);
        if (lote != null) {
            System.out.println("   ID: " + lote.getIdLote() + " | " + lote.getNumeroLote() + 
                             " | Cantidad: " + lote.getCantidadDisponible());
        }
        
        System.out.println("\n3. LISTANDO LOTES...");
        List<Lote> lotes = loteDAO.listarTodosLosLotes();
        System.out.println("   Total: " + lotes.size());
        for (Lote l : lotes) {
            System.out.println("   - " + l.getNumeroLote() + " | Cantidad: " + l.getCantidadDisponible());
        }
        
        System.out.println("\n4. ACTUALIZANDO LOTE...");
        loteDAO.actualizarLote(1, 480);
        
        // ============================================
        // RESUMEN FINAL
        // ============================================
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  RESUMEN FINAL");
        System.out.println("=".repeat(60));
        
        System.out.println("\n  Usuarios:  " + usuarioDAO.listarTodosLosUsuarios().size());
        System.out.println("  Insumos:   " + insumoDAO.listarTodosLosInsumos().size());
        System.out.println("  Servicios: " + servicioDAO.listarTodosLosServicios().size());
        System.out.println("  Lotes:     " + loteDAO.listarTodosLosLotes().size());
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  PRUEBA COMPLETADA - 50% DEL PROYECTO");
        System.out.println("=".repeat(60) + "\n");
    }
}