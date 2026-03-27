package service;

import model.Vehiculo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class VehiculoServiceImpl implements VehiculoService {
    private static List<Vehiculo> vehiculos = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public List<Vehiculo> findAll() {
        return new ArrayList<>(vehiculos);
    }

    @Override
    public Vehiculo findById(int id) {
        Optional<Vehiculo> vehiculo = vehiculos.stream().filter(v -> v.getId() == id).findFirst();
        return vehiculo.orElse(null);
    }

    @Override
    public void save(Vehiculo vehiculo) {
        vehiculo.setId(nextId++);
        vehiculos.add(vehiculo);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        for (int i = 0; i < vehiculos.size(); i++) {
            if (vehiculos.get(i).getId() == vehiculo.getId()) {
                vehiculos.set(i, vehiculo);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        vehiculos.removeIf(v -> v.getId() == id);
    }

    @Override
    public List<Vehiculo> findByClienteId(int clienteId) {
        return vehiculos.stream().filter(v -> v.getClienteId() == clienteId).collect(Collectors.toList());
    }
}