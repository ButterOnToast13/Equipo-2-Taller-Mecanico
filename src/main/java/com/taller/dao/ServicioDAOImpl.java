package com.taller.dao;

import com.taller.model.Servicio;
import java.util.ArrayList;
import java.util.List;

public class ServicioDAOImpl implements ServicioDAO {
    private static List<Servicio> servicios = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Servicio servicio) {
        servicio.setIdServicio(nextId++);
        servicios.add(servicio);
    }

    @Override
    public Servicio findById(int id) {
        return servicios.stream().filter(s -> s.getIdServicio() == id).findFirst().orElse(null);
    }

    @Override
    public List<Servicio> findAll() {
        return new ArrayList<>(servicios);
    }

    @Override
    public void update(Servicio servicio) {
        Servicio existing = findById(servicio.getIdServicio());
        if (existing != null) {
            int index = servicios.indexOf(existing);
            servicios.set(index, servicio);
        }
    }

    @Override
    public void delete(int id) {
        servicios.removeIf(s -> s.getIdServicio() == id);
    }
}