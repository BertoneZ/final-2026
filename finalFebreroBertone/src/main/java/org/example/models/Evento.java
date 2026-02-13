package org.example.models;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name="Eventos")
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEvento")
    private int idEvento;

    @ManyToOne
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente;

    @Column(name = "fechaEvento")
    private LocalDateTime fechaEvento;

    @Column(name = "descripcion")
    private String descripcion;
    @Column (name= "precio")
    private double precio;

    @Column(name= "tipoEvento")
    private TipoEvento tipoEvento;
    @Convert(converter = EstadoEventoConverter.class)
    private EstadoEvento estado;

    public Evento() {
    }

    public Evento(Cliente cliente, LocalDateTime fechaEvento, String descripcion, double precio, TipoEvento tipoEvento, EstadoEvento estado) {
        this.cliente = cliente;
        this.fechaEvento = fechaEvento;
        this.descripcion = descripcion;
        this.precio = precio;
        this.tipoEvento = tipoEvento;
        this.estado = estado;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDateTime getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDateTime fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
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