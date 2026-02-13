package org.example.dto;

import org.example.models.Cliente;

public class ClienteDTO {
    private int idCliente;
    private String nombre;
    private String telefono;
    private String email;
    private String direccion;
    private boolean tieneEvento;



    public Cliente toEntity() {
        Cliente cliente = new Cliente();
        cliente.setIdCliente(this.idCliente);
        cliente.setNombre(this.nombre);
        cliente.setTelefono(this.telefono);
        cliente.setEmail(this.email);
        cliente.setDireccion(this.direccion);
        cliente.setTieneEvento(this.tieneEvento);
        return cliente;
    }

    public static ClienteDTO fromEntity(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        ClienteDTO dto = new ClienteDTO();
        dto.setIdCliente(cliente.getIdCliente());
        dto.setNombre(cliente.getNombre());
        dto.setTelefono(cliente.getTelefono());
        dto.setEmail(cliente.getEmail());
        dto.setNombre(cliente.getNombre());
        dto.setTelefono(cliente.getTelefono());
        dto.setEmail(cliente.getEmail());
        dto.setDireccion(cliente.getDireccion());
        dto.setTieneEvento(cliente.isTieneEvento());
        return dto;
    }

    public boolean isTieneEvento() {
        return tieneEvento;
    }

    public void setTieneEvento(boolean tieneEvento) {
        this.tieneEvento = tieneEvento;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
