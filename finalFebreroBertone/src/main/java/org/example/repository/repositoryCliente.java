package org.example.repository;

import org.example.dto.ClienteDTO;
import org.example.dto.filtroClienteDTO;
import org.example.models.Cliente;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.stream.Collectors;

public class repositoryCliente {

    public ClienteDTO crearCliente(ClienteDTO dto) {
        try (Session session = HibernateUtil.getSession()) {
            session.beginTransaction();
            Cliente cliente = dto.toEntity();
            session.persist(cliente);
            session.getTransaction().commit();

            dto.setIdCliente(cliente.getIdCliente());
            return dto;
        }
    }

    public ClienteDTO leerPorId(Long id) {
        try (Session session = HibernateUtil.getSession()) {
            Cliente cliente = session.get(Cliente.class, id);
            if (cliente == null) {
                return null;
            }
            return ClienteDTO.fromEntity(cliente);
        }
    }

    public List<ClienteDTO> leerTodos() {
        try (Session session = HibernateUtil.getSession()) {
            List<Cliente> lista = session.createQuery("FROM Cliente", Cliente.class).list();
            return lista.stream()
                    .map(ClienteDTO::fromEntity)
                    .collect(Collectors.toList());
        }
    }

    public boolean actualizarCliente(ClienteDTO clienteDTO) {
        try (Session session = HibernateUtil.getSession()) {
            session.beginTransaction();
            Cliente cliente = session.get(Cliente.class, clienteDTO.getIdCliente());
            if (cliente == null) {
                session.getTransaction().rollback();
                return false;
            }
            cliente.setNombre(clienteDTO.getNombre());
            cliente.setTelefono(clienteDTO.getTelefono());
            cliente.setEmail(clienteDTO.getEmail());
            cliente.setDireccion(clienteDTO.getDireccion());
            cliente.setTieneEvento(clienteDTO.isTieneEvento());
            session.merge(cliente);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean eliminarCliente(Long id) {
        try (Session session = HibernateUtil.getSession()) {
            session.beginTransaction();
            Cliente cliente = session.get(Cliente.class, id);
            if (cliente == null) {
                session.getTransaction().rollback();
                return false;
            }
            session.remove(cliente);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public List<Cliente> buscarClientesConFiltros(filtroClienteDTO filtro) {
        try (Session session = HibernateUtil.getSession()) {
            StringBuilder hql = new StringBuilder("FROM Cliente c WHERE 1=1");

            if (filtro.getNombre() != null && !filtro.getNombre().isEmpty()) {
                hql.append(" AND c.nombre LIKE :nombre");
            }
            if (filtro.getDireccion() != null && !filtro.getDireccion().isEmpty()) {
                hql.append(" AND c.direccion LIKE :direccion");
            }
            if (filtro.getTieneEvento() != null) {
                if (filtro.getTieneEvento()) {
                    hql.append(" AND EXISTS (SELECT 1 FROM Evento e WHERE e.cliente.idCliente = c.idCliente AND e.fechaEvento > CURRENT_DATE)");
                } else {
                    hql.append(" AND NOT EXISTS (SELECT 1 FROM Evento e WHERE e.cliente.idCliente = c.idCliente AND e.fechaEvento > CURRENT_DATE)");
                }
            }

            Query<Cliente> query = session.createQuery(hql.toString(), Cliente.class);

            if (filtro.getNombre() != null && !filtro.getNombre().isEmpty()) {
                query.setParameter("nombre", "%" + filtro.getNombre() + "%");
            }
            if (filtro.getDireccion() != null && !filtro.getDireccion().isEmpty()) {
                query.setParameter("direccion", "%" + filtro.getDireccion() + "%");
            }

            return query.list();
        }
    }
}

