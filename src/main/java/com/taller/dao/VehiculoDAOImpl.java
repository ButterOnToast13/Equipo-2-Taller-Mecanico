package com.taller.dao;

import com.taller.model.Vehiculo;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOImpl implements VehiculoDAO {
    private static List<Vehiculo> vehiculos = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Vehiculo vehiculo) {
        vehiculo.setIdVehiculo(nextId++);
        vehiculos.add(vehiculo);
    }

    @Override
    public Vehiculo findById(int id) {
        return vehiculos.stream().filter(v -> v.getIdVehiculo() == id).findFirst().orElse(null);
    }

    @Override
    public List<Vehiculo> findAll() {
        return new ArrayList<>(vehiculos);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        Vehiculo existing = findById(vehiculo.getIdVehiculo());
        if (existing != null) {
            int index = vehiculos.indexOf(existing);
            vehiculos.set(index, vehiculo);
        }
    }

    @Override
    public void delete(int id) {
        vehiculos.removeIf(v -> v.getIdVehiculo() == id);
    }

    @Override
    public List<Vehiculo> findByCliente(int idCliente) {
        return vehiculos.stream().filter(v -> v.getIdCliente() == idCliente).collect(ArrayList::new, (list, v) -> list.add(v), ArrayList::addAll);
    }
}