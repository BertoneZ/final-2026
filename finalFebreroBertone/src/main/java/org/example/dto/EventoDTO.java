package org.example.dto;

import java.time.LocalDateTime;
import org.example.models.EstadoEvento;
import org.example.models.*;


public class EventoDTO {
    private int idEvento;
    private String descripcion;
    private LocalDateTime fecha;
    private ClienteDTO cliente;
    private LocalDateTime fechaIngreso;
    private double precio;
    private EstadoEvento estado;
    private TipoEvento tipoEvento;

    public Evento toEntity() {
        Evento evento = new Evento();
        evento.setDescripcion(this.descripcion);
        evento.setFechaEvento(this.fechaIngreso);
        evento.setCliente(this.cliente.toEntity());
        evento.setEstado(EstadoEvento.valueOf(this.getEstado().name()));
        evento.setTipoEvento(TipoEvento.valueOf(this.getTipoEvento().name()));
        return evento;
    }

    public static EventoDTO fromEntity(Evento evento) {
        if (evento == null) {
            return null;
        }
        EventoDTO dto = new EventoDTO();
        dto.setIdEvento(evento.getIdEvento());
        dto.setDescripcion(evento.getDescripcion());
        dto.setFechaIngreso(evento.getFechaEvento());
        dto.setCliente(ClienteDTO.fromEntity(evento.getCliente()));
        dto.setEstado(evento.getEstado());
        dto.setTipoEvento(evento.getTipoEvento());
        return dto;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public EstadoEvento getEstado() {
        return estado;
    }

    public void setEstado(EstadoEvento estado) {
        this.estado = estado;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }
}
