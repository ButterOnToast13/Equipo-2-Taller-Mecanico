package service;

import model.OrdenServicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrdenServicioServiceImpl implements OrdenServicioService {
    private static List<OrdenServicio> ordenes = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public List<OrdenServicio> findAll() {
        return new ArrayList<>(ordenes);
    }

    @Override
    public OrdenServicio findById(int id) {
        Optional<OrdenServicio> orden = ordenes.stream().filter(o -> o.getId() == id).findFirst();
        return orden.orElse(null);
    }

    @Override
    public void save(OrdenServicio orden) {
        orden.setId(nextId++);
        ordenes.add(orden);
    }

    @Override
    public void update(OrdenServicio orden) {
        for (int i = 0; i < ordenes.size(); i++) {
            if (ordenes.get(i).getId() == orden.getId()) {
                ordenes.set(i, orden);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        ordenes.removeIf(o -> o.getId() == id);
    }

    @Override
    public List<OrdenServicio> findByTurnoId(int turnoId) {
        return ordenes.stream().filter(o -> o.getTurnoId() == turnoId).collect(Collectors.toList());
    }
}