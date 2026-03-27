package service;

import model.Cliente;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteServiceImpl implements ClienteService {
    private static List<Cliente> clientes = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public List<Cliente> findAll() {
        return new ArrayList<>(clientes);
    }

    @Override
    public Cliente findById(int id) {
        Optional<Cliente> cliente = clientes.stream().filter(c -> c.getId() == id).findFirst();
        return cliente.orElse(null);
    }

    @Override
    public void save(Cliente cliente) {
        cliente.setId(nextId++);
        clientes.add(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == cliente.getId()) {
                clientes.set(i, cliente);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        clientes.removeIf(c -> c.getId() == id);
    }
}