package org.example.dto;

import org.example.models.TipoEvento;

import java.time.LocalDateTime;

public class filtrosEventoDTO {
    private TipoEvento tipoEvento;
    private LocalDateTime fechaDesde;
    private LocalDateTime fechaHasta;
    private LocalDateTime mes;
    private LocalDateTime año;
    private int cantidadEventos;
    private double gananciaTotal;


    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public LocalDateTime getFechaDesde() {
        return fechaDesde;
    }

    public void setFechaDesde(LocalDateTime fechaDesde) {
        this.fechaDesde = fechaDesde;
    }

    public LocalDateTime getFechaHasta() {
        return fechaHasta;
    }

    public void setFechaHasta(LocalDateTime fechaHasta) {
        this.fechaHasta = fechaHasta;
    }

    public LocalDateTime getMes() {
        return mes;
    }

    public void setMes(LocalDateTime mes) {
        this.mes = mes;
    }

    public LocalDateTime getAño() {
        return año;
    }

    public void setAño(LocalDateTime año) {
        this.año = año;
    }

    public int getCantidadEventos() {
        return cantidadEventos;
    }

    public void setCantidadEventos(int cantidadEventos) {
        this.cantidadEventos = cantidadEventos;
    }

    public double getGananciaTotal() {
        return gananciaTotal;
    }

    public void setGananciaTotal(double gananciaTotal) {
        this.gananciaTotal = gananciaTotal;
    }
}
