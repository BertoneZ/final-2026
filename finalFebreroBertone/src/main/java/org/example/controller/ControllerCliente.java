package org.example.controller;

import org.example.dto.ClienteDTO;
import org.example.dto.filtroClienteDTO;
import org.example.service.logicaCliente;

import java.util.List;

public class ControllerCliente {

    private final logicaCliente servicio;

    public ControllerCliente() {
        this.servicio = new logicaCliente();
    }

    /**

     * @param clienteDTO
     * @return
     */
    public ClienteDTO crearCliente(ClienteDTO clienteDTO) {
        try {
            if (clienteDTO == null) {
                System.out.println("Error: El cliente no puede ser nulo");
                return null;
            }

            ClienteDTO resultado = servicio.crearCliente(clienteDTO);
            if (resultado != null) {
                System.out.println("Cliente creado exitosamente con ID: " + resultado.getIdCliente());
            } else {
                System.out.println("Error: No se pudo crear el cliente. Verifique los datos ingresados.");
            }
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al crear cliente: " + e.getMessage());
            return null;
        }
    }

    /**

     * @param id
     * @return
     */
    public ClienteDTO obtenerClientePorId(Long id) {
        try {
            if (id == null || id <= 0) {
                System.out.println("Error: ID inválido");
                return null;
            }

            ClienteDTO cliente = servicio.leerClientePorId(id);
            if (cliente == null) {
                System.out.println("No se encontró cliente con ID: " + id);
            }
            return cliente;
        } catch (Exception e) {
            System.out.println("Error al buscar cliente: " + e.getMessage());
            return null;
        }
    }

    /**

     * @return
     */
    public List<ClienteDTO> listarTodosLosClientes() {
        try {
            List<ClienteDTO> clientes = servicio.listarTodosLosClientes();
            System.out.println("Total de clientes encontrados: " + clientes.size());
            return clientes;
        } catch (Exception e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
            return List.of();
        }
    }

    /**

     * @param clienteDTO
     * @return
     */
    public boolean actualizarCliente(ClienteDTO clienteDTO) {
        try {
            if (clienteDTO == null || clienteDTO.getIdCliente() <= 0) {
                System.out.println("Error: El cliente y su ID no pueden ser nulos o inválidos");
                return false;
            }

            boolean resultado = servicio.actualizarCliente(clienteDTO);
            if (resultado) {
                System.out.println("Cliente actualizado exitosamente");
            } else {
                System.out.println("No se pudo actualizar el cliente. Verifique que exista y los datos sean válidos.");
            }
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }


    /**
     * @param filtro
     * @return
     */
    public List<filtroClienteDTO> buscarClientesConFiltros(filtroClienteDTO filtro) {
        try {
            if (filtro == null) {
                System.out.println("Error: El filtro no puede ser nulo");
                return List.of();
            }

            List<filtroClienteDTO> resultado = servicio.buscarClientes(filtro);
            System.out.println("Clientes encontrados con los filtros: " + resultado.size());
            return resultado;
        } catch (Exception e) {
            System.out.println("Error al buscar clientes con filtros: " + e.getMessage());
            return List.of();
        }
    }

    /**

     * @param nombre
     * @return
     */
    public List<filtroClienteDTO> buscarClientesPorNombre(String nombre) {
        filtroClienteDTO filtro = new filtroClienteDTO();
        filtro.setNombre(nombre);
        return buscarClientesConFiltros(filtro);
    }

    /**

     * @param direccion
     * @return
     */
    public List<filtroClienteDTO> buscarClientesPorDireccion(String direccion) {
        filtroClienteDTO filtro = new filtroClienteDTO();
        filtro.setDireccion(direccion);
        return buscarClientesConFiltros(filtro);
    }

    /**

     * @param tieneEvento
     * @return
     */
    public List<filtroClienteDTO> buscarClientesPorEvento(boolean tieneEvento) {
        filtroClienteDTO filtro = new filtroClienteDTO();
        filtro.setTieneEvento(tieneEvento);
        return buscarClientesConFiltros(filtro);
    }
}

