package com.taller.dao;

import com.taller.model.OrdenServicio;
import java.util.ArrayList;
import java.util.List;

public class OrdenServicioDAOImpl implements OrdenServicioDAO {
    private static List<OrdenServicio> ordenes = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(OrdenServicio orden) {
        orden.setIdOrden(nextId++);
        ordenes.add(orden);
    }

    @Override
    public OrdenServicio findById(int id) {
        return ordenes.stream().filter(o -> o.getIdOrden() == id).findFirst().orElse(null);
    }

    @Override
    public List<OrdenServicio> findAll() {
        return new ArrayList<>(ordenes);
    }

    @Override
    public void update(OrdenServicio orden) {
        OrdenServicio existing = findById(orden.getIdOrden());
        if (existing != null) {
            int index = ordenes.indexOf(existing);
            ordenes.set(index, orden);
        }
    }

    @Override
    public void delete(int id) {
        ordenes.removeIf(o -> o.getIdOrden() == id);
    }

    @Override
    public List<OrdenServicio> findByTurno(int idTurno) {
        return ordenes.stream().filter(o -> o.getIdTurno() == idTurno).collect(ArrayList::new, (list, o) -> list.add(o), ArrayList::addAll);
    }
}