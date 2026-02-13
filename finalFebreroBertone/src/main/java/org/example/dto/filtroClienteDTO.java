package org.example.dto;

public class filtroClienteDTO {
    private String nombre;
    private String direccion;
    private Boolean tieneEvento;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Boolean getTieneEvento() {
        return tieneEvento;
    }

    public void setTieneEvento(Boolean tieneEvento) {
        this.tieneEvento = tieneEvento;
    }
}
