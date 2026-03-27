package com.taller.business;

import com.taller.dao.ClienteDAO;
import com.taller.dao.ClienteDAOImpl;
import com.taller.model.Cliente;
import java.util.List;

public class ClienteService {
    private ClienteDAO clienteDAO;

    public ClienteService() {
        this.clienteDAO = new ClienteDAOImpl();
    }

    public void crearCliente(Cliente cliente) {
        if (cliente.getNombre() == null || cliente.getNombre().isEmpty()) {
            throw new IllegalArgumentException("Nombre es obligatorio");
        }
        clienteDAO.save(cliente);
    }

    public Cliente obtenerCliente(int id) {
        return clienteDAO.findById(id);
    }

    public List<Cliente> obtenerTodosClientes() {
        return clienteDAO.findAll();
    }

    public void actualizarCliente(Cliente cliente) {
        if (cliente.getNombre() == null || cliente.getNombre().isEmpty()) {
            throw new IllegalArgumentException("Nombre es obligatorio");
        }
        clienteDAO.update(cliente);
    }

    public void eliminarCliente(int id) {
        clienteDAO.delete(id);
    }
}