package com.taller.dao;

import com.taller.model.Cliente;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {
    private static List<Cliente> clientes = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Cliente cliente) {
        cliente.setIdCliente(nextId++);
        clientes.add(cliente);
    }

    @Override
    public Cliente findById(int id) {
        return clientes.stream().filter(c -> c.getIdCliente() == id).findFirst().orElse(null);
    }

    @Override
    public List<Cliente> findAll() {
        return new ArrayList<>(clientes);
    }

    @Override
    public void update(Cliente cliente) {
        Cliente existing = findById(cliente.getIdCliente());
        if (existing != null) {
            int index = clientes.indexOf(existing);
            clientes.set(index, cliente);
        }
    }

    @Override
    public void delete(int id) {
        clientes.removeIf(c -> c.getIdCliente() == id);
    }
}