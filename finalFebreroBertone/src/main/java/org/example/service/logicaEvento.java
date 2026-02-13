package org.example.service;

import org.example.dto.EventoDTO;
import org.example.models.Evento;
import org.example.models.TipoEvento;
import org.example.repository.repositoryEvento;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;
import org.example.dto.filtrosEventoDTO;

public class logicaEvento {

    private final repositoryEvento repository;

    public logicaEvento() {
        this.repository = new repositoryEvento();
    }


    public static int calcularPrecio(EventoDTO eventoDTO) {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime fechaEvento = eventoDTO.getFechaIngreso();
        long diasHastaEvento = ChronoUnit.DAYS.between(ahora, fechaEvento);

        if (diasHastaEvento < 0) {
            return 0;
        }
        if (eventoDTO.getTipoEvento() == null) {
            return 0;
        }

        if (eventoDTO.getTipoEvento() == TipoEvento.Conferencia || eventoDTO.getTipoEvento() == TipoEvento.Seminario) {
            if (diasHastaEvento <= 30) {
                return 2000;
            } else {
                return 1500;
            }
        } else if (eventoDTO.getTipoEvento() == TipoEvento.Taller) {
            if (diasHastaEvento <= 30) {
                return 1200;
            } else {
                return 900;
            }
        }
        return 0;
    }

    public static boolean modificarEvento(EventoDTO eventoDTO) {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime fechaEvento = eventoDTO.getFechaIngreso();

        if(fechaEvento == null || eventoDTO.getTipoEvento() == null || eventoDTO.getEstado() == null){
            return false;
        }

        if (fechaEvento.isBefore(ahora)) {
            return false;
        }
        if (fechaEvento.isAfter(ahora.plusDays(30))) {
            return false;
        }

        return true;
    }

    public List<filtrosEventoDTO> buscarYAgruparEventos(TipoEvento tipoEvento, LocalDateTime fechaDesde, LocalDateTime fechaHasta) {
        List<Evento> eventos = repository.buscarEventosConFiltros(tipoEvento, fechaDesde, fechaHasta);

        return eventos.stream()
                .collect(Collectors.groupingBy(e -> e.getFechaEvento().getMonth()))
                .entrySet().stream()
                .map(entry -> {
                    filtrosEventoDTO dto = new filtrosEventoDTO();
                    dto.setMes(LocalDateTime.now().withMonth(entry.getKey().getValue()).withDayOfMonth(1));
                    dto.setCantidadEventos(entry.getValue().size());
                    dto.setGananciaTotal(entry.getValue().stream().mapToDouble(Evento::getPrecio).sum());
                    return dto;
                })
                .collect(Collectors.toList());
    }


    public EventoDTO crearEvento(EventoDTO eventoDTO) {
        int precio = calcularPrecio(eventoDTO);
        eventoDTO.setPrecio(precio);
        return repository.crearEvento(eventoDTO);
    }

    public EventoDTO leerEventoPorId(Long id) {
        return repository.leerPorId(id);
    }

    public List<EventoDTO> listarTodosLosEventos() {
        return repository.leerTodos();
    }

    public boolean actualizarEvento(EventoDTO eventoDTO) {
        return repository.actualizarEvento(eventoDTO);
    }


}
