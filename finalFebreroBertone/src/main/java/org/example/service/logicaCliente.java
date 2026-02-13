package org.example.service;

import org.example.dto.filtroClienteDTO;
import org.example.dto.ClienteDTO;
import org.example.models.Cliente;
import org.example.repository.repositoryCliente;

import java.util.List;
import java.util.stream.Collectors;

public class logicaCliente {

    private final repositoryCliente repository;

    public logicaCliente() {
        this.repository = new repositoryCliente();
    }


    public List<filtroClienteDTO> buscarClientes(filtroClienteDTO filtro) {
        List<Cliente> clientes = repository.buscarClientesConFiltros(filtro);
        return clientes.stream()
                .map(c -> {
                    filtroClienteDTO dto = new filtroClienteDTO();
                    dto.setNombre(c.getNombre());
                    dto.setDireccion(c.getDireccion());
                    dto.setTieneEvento(c.isTieneEvento());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public boolean validarCliente(ClienteDTO clienteDTO) {
        if (clienteDTO == null) {
            return false;
        }


        if (clienteDTO.getNombre() == null || clienteDTO.getNombre().trim().isEmpty()) {
            return false;
        }

        if (clienteDTO.getEmail() != null && !clienteDTO.getEmail().isEmpty()) {
            if (!clienteDTO.getEmail().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                return false;
            }
        }

        if (clienteDTO.getTelefono() != null && clienteDTO.getTelefono().trim().isEmpty()) {
            return false;
        }

        return true;
    }

    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
        if (!validarCliente(clienteDTO)) {
            return null;
        }
        return repository.crearCliente(clienteDTO);
    }

    public ClienteDTO leerClientePorId(Long id) {
        return repository.leerPorId(id);
    }

    public List<ClienteDTO> listarTodosLosClientes() {
        return repository.leerTodos();
    }

    public boolean actualizarCliente(ClienteDTO clienteDTO) {
        if (!validarCliente(clienteDTO)) {
            return false;
        }
        return repository.actualizarCliente(clienteDTO);
    }

}





