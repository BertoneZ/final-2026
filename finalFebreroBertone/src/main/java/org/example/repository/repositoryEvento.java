package org.example.repository;

import org.example.dto.EventoDTO;
import org.example.models.Evento;
import org.example.models.TipoEvento;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import static org.example.service.logicaEvento.calcularPrecio;
import static org.example.service.logicaEvento.modificarEvento;

public class repositoryEvento {


    public EventoDTO crearEvento(EventoDTO dto)  {
        try (Session session = HibernateUtil.getSession()) {
            session.beginTransaction();
            Evento evento = dto.toEntity();
            session.persist(evento);
            session.getTransaction().commit();

            dto.setIdEvento(evento.getIdEvento());
            return dto;
        }
    }
    public boolean actualizarEvento(EventoDTO eventoDTO){
        if (!modificarEvento(eventoDTO)) {
            return false;
        }
        int nuevoPrecio = calcularPrecio(eventoDTO);
        eventoDTO.setPrecio(nuevoPrecio);
        try (Session session = HibernateUtil.getSession()) {
            session.beginTransaction();
            Evento evento = session.get(Evento.class, eventoDTO.getIdEvento());
            if (evento == null) {
                return false;
            }
            evento.setDescripcion(eventoDTO.getDescripcion());
            evento.setFechaEvento(eventoDTO.getFechaIngreso());
            evento.setPrecio(eventoDTO.getPrecio());
            evento.setEstado(eventoDTO.getEstado());
            evento.setTipoEvento(eventoDTO.getTipoEvento());
            session.merge(evento);
            session.getTransaction().commit();
            return true;
        }
    }
    public List<EventoDTO> leerTodos() {
        try (Session session = HibernateUtil.getSession()) {
            List<Evento> lista = session.createQuery("FROM Evento", Evento.class).list();
            return lista.stream()
                    .map(EventoDTO::fromEntity)
                    .collect(Collectors.toList());
        }
    }

    public EventoDTO leerPorId(Long id) {
        try (Session session = HibernateUtil.getSession()) {
            Evento evento = session.get(Evento.class, id);
            if (evento == null) {
                return null;
            }
            return EventoDTO.fromEntity(evento);
        }
    }



    public List<Evento> buscarEventosConFiltros(TipoEvento tipoEvento, LocalDateTime fechaDesde, LocalDateTime fechaHasta) {
        try (Session session = HibernateUtil.getSession()) {
            StringBuilder queryBuilder = new StringBuilder("SELECT e FROM Evento e WHERE 1=1");
            if (tipoEvento != null) {
                queryBuilder.append(" AND e.tipoEvento = :tipoEvento");
            }
            if (fechaDesde != null) {
                queryBuilder.append(" AND e.fechaEvento >= :fechaDesde");
            }
            if (fechaHasta != null) {
                queryBuilder.append(" AND e.fechaEvento <= :fechaHasta");
            }

            var query = session.createQuery(queryBuilder.toString(), Evento.class);

            if (tipoEvento != null) {
                query.setParameter("tipoEvento", tipoEvento);
            }
            if (fechaDesde != null) {
                query.setParameter("fechaDesde", fechaDesde);
            }
            if (fechaHasta != null) {
                query.setParameter("fechaHasta", fechaHasta);
            }

            return query.list();
        }
    }
}
