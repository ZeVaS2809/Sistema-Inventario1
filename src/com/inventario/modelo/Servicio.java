package com.inventario.modelo;

public class Servicio {
    
    private int idServicio;
    private String nombreServicio;
    private String descripcion;
    private String activo;

    // Constructor vacío
    public Servicio() {
    }

    // Constructor con parámetros
    public Servicio(int idServicio, String nombreServicio, String descripcion, String activo) {
        this.idServicio = idServicio;
        this.nombreServicio = nombreServicio;
        this.descripcion = descripcion;
        this.activo = activo;
    }

    // Getters
    public int getIdServicio() {
        return idServicio;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getActivo() {
        return activo;
    }

    // Setters
    public void setIdServicio(int idServicio) {
        this.idServicio = idServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setActivo(String activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Servicio{" +
                "idServicio=" + idServicio +
                ", nombreServicio='" + nombreServicio + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", activo='" + activo + '\'' +
                '}';
    }
}