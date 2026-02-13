package org.example.controller;

import org.example.dto.EventoDTO;
import org.example.dto.filtrosEventoDTO;
import org.example.models.TipoEvento;
import org.example.service.logicaEvento;

import java.time.LocalDateTime;
import java.util.List;

public class ControllerEvento {

    private final logicaEvento servicio;

    public ControllerEvento() {
        this.servicio = new logicaEvento();
    }

    /**

     * @param eventoDTO d
     * @return
     */
    public EventoDTO crearEvento(EventoDTO eventoDTO) {
        try {
            if (eventoDTO == null) {
                System.out.println("Error: El evento no puede ser nulo");
                return null;
            }

            if (eventoDTO.getFechaIngreso() == null || eventoDTO.getTipoEvento() == null || eventoDTO.getEstado() == null) {
                System.out.println("Error: Fecha, tipo de evento y estado son obligatorios");
                return null;
            }

            EventoDTO resultado = servicio.crearEvento(eventoDTO);
            if (resultado != null) {
                System.out.println("Evento creado exitosamente con ID: " + resultado.getIdEvento());
            }
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al crear evento: " + e.getMessage());
            return null;
        }
    }

    /**

     * @param id
     * @return
     */
    public EventoDTO obtenerEventoPorId(Long id) {
        try {
            if (id == null || id <= 0) {
                System.out.println("Error: ID inválido");
                return null;
            }

            EventoDTO evento = servicio.leerEventoPorId(id);
            if (evento == null) {
                System.out.println("No se encontró evento con ID: " + id);
            }
            return evento;
        } catch (Exception e) {
            System.out.println("Error al buscar evento: " + e.getMessage());
            return null;
        }
    }

    /**

     * @return
     */
    public List<EventoDTO> listarTodosLosEventos() {
        try {
            List<EventoDTO> eventos = servicio.listarTodosLosEventos();
            System.out.println("Total de eventos encontrados: " + eventos.size());
            return eventos;
        } catch (Exception e) {
            System.out.println("Error al listar eventos: " + e.getMessage());
            return List.of();
        }
    }

    /**

     * @param eventoDTO
     * @return
     */
    public boolean actualizarEvento(EventoDTO eventoDTO) {
        try {
            if (eventoDTO == null || eventoDTO.getIdEvento() <= 0) {
                System.out.println("Error: El evento y su ID no pueden ser nulos o inválidos");
                return false;
            }

            boolean resultado = servicio.actualizarEvento(eventoDTO);
            if (resultado) {
                System.out.println("Evento actualizado exitosamente");
            } else {
                System.out.println("No se pudo actualizar el evento. Verifique las validaciones de negocio.");
            }
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al actualizar evento: " + e.getMessage());
            return false;
        }
    }


    /**

     * @param tipoEvento
     * @param fechaDesde
     * @param fechaHasta
     * @return
     */
    public List<filtrosEventoDTO> buscarYAgruparEventosPorMes(TipoEvento tipoEvento, LocalDateTime fechaDesde, LocalDateTime fechaHasta) {
        try {
            List<filtrosEventoDTO> resultado = servicio.buscarYAgruparEventos(tipoEvento, fechaDesde, fechaHasta);
            System.out.println("Eventos agrupados por mes: " + resultado.size() + " meses encontrados");
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al buscar y agrupar eventos: " + e.getMessage());
            return List.of();
        }
    }

    /**

     * @param eventoDTO
     * @return
     */
    public int calcularPrecioEvento(EventoDTO eventoDTO) {
        try {
            if (eventoDTO == null) {
                System.out.println("Error: El evento no puede ser nulo");
                return 0;
            }

            int precio = logicaEvento.calcularPrecio(eventoDTO);
            System.out.println("Precio calculado: $" + precio);
            return precio;
        } catch (Exception e) {
            System.out.println("Error al calcular precio: " + e.getMessage());
            return 0;
        }
    }

    /**

     * @param eventoDTO
     * @return
     */
    public boolean validarModificacionEvento(EventoDTO eventoDTO) {
        try {
            if (eventoDTO == null) {
                System.out.println("Error: El evento no puede ser nulo");
                return false;
            }

            boolean resultado = logicaEvento.modificarEvento(eventoDTO);
            if (!resultado) {
                System.out.println("El evento no cumple con las validaciones para ser modificado");
            }
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al validar modificación: " + e.getMessage());
            return false;
        }
    }
}
