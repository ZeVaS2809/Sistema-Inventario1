package com.inventario.modelo;

public class Insumo {
    
    private int idInsumo;
    private String codigoInsumo;
    private String nombreInsumo;
    private String descripcion;
    private String unidadMedida;
    private int stockMinimo;
    private String activo;

    // Constructor vacío
    public Insumo() {
    }

    // Constructor con parámetros
    public Insumo(int idInsumo, String codigoInsumo, String nombreInsumo, 
                  String descripcion, String unidadMedida, int stockMinimo, String activo) {
        this.idInsumo = idInsumo;
        this.codigoInsumo = codigoInsumo;
        this.nombreInsumo = nombreInsumo;
        this.descripcion = descripcion;
        this.unidadMedida = unidadMedida;
        this.stockMinimo = stockMinimo;
        this.activo = activo;
    }

    // Getters
    public int getIdInsumo() {
        return idInsumo;
    }

    public String getCodigoInsumo() {
        return codigoInsumo;
    }

    public String getNombreInsumo() {
        return nombreInsumo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public String getActivo() {
        return activo;
    }

    // Setters
    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public void setCodigoInsumo(String codigoInsumo) {
        this.codigoInsumo = codigoInsumo;
    }

    public void setNombreInsumo(String nombreInsumo) {
        this.nombreInsumo = nombreInsumo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Insumo{" +
                "idInsumo=" + idInsumo +
                ", codigoInsumo='" + codigoInsumo + '\'' +
                ", nombreInsumo='" + nombreInsumo + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", unidadMedida='" + unidadMedida + '\'' +
                ", stockMinimo=" + stockMinimo +
                ", activo='" + activo + '\'' +
                '}';
    }
}