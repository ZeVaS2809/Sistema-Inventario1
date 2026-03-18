package com.inventario.modelo;

import java.sql.Date;

public class Lote {
    
    private int idLote;
    private int idInsumo;
    private String numeroLote;
    private Date fechaIngreso;
    private Date fechaVencimiento;
    private int cantidadInicial;
    private int cantidadDisponible;
    private String estadoLote;

    // Constructor vacío
    public Lote() {
    }

    // Constructor con parámetros
    public Lote(int idLote, int idInsumo, String numeroLote, Date fechaIngreso, 
                Date fechaVencimiento, int cantidadInicial, int cantidadDisponible, String estadoLote) {
        this.idLote = idLote;
        this.idInsumo = idInsumo;
        this.numeroLote = numeroLote;
        this.fechaIngreso = fechaIngreso;
        this.fechaVencimiento = fechaVencimiento;
        this.cantidadInicial = cantidadInicial;
        this.cantidadDisponible = cantidadDisponible;
        this.estadoLote = estadoLote;
    }

    // Getters
    public int getIdLote() {
        return idLote;
    }

    public int getIdInsumo() {
        return idInsumo;
    }

    public String getNumeroLote() {
        return numeroLote;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public Date getFechaVencimiento() {
        return fechaVencimiento;
    }

    public int getCantidadInicial() {
        return cantidadInicial;
    }

    public int getCantidadDisponible() {
        return cantidadDisponible;
    }

    public String getEstadoLote() {
        return estadoLote;
    }

    // Setters
    public void setIdLote(int idLote) {
        this.idLote = idLote;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public void setFechaVencimiento(Date fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setCantidadInicial(int cantidadInicial) {
        this.cantidadInicial = cantidadInicial;
    }

    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible;
    }

    public void setEstadoLote(String estadoLote) {
        this.estadoLote = estadoLote;
    }

    @Override
    public String toString() {
        return "Lote{" +
                "idLote=" + idLote +
                ", idInsumo=" + idInsumo +
                ", numeroLote='" + numeroLote + '\'' +
                ", fechaIngreso=" + fechaIngreso +
                ", fechaVencimiento=" + fechaVencimiento +
                ", cantidadInicial=" + cantidadInicial +
                ", cantidadDisponible=" + cantidadDisponible +
                ", estadoLote='" + estadoLote + '\'' +
                '}';
    }
}