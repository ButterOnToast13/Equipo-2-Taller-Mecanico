package com.taller.dao;

import com.taller.model.Turno;
import java.util.ArrayList;
import java.util.List;

public class TurnoDAOImpl implements TurnoDAO {
    private static List<Turno> turnos = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Turno turno) {
        turno.setIdTurno(nextId++);
        turnos.add(turno);
    }

    @Override
    public Turno findById(int id) {
        return turnos.stream().filter(t -> t.getIdTurno() == id).findFirst().orElse(null);
    }

    @Override
    public List<Turno> findAll() {
        return new ArrayList<>(turnos);
    }

    @Override
    public void update(Turno turno) {
        Turno existing = findById(turno.getIdTurno());
        if (existing != null) {
            int index = turnos.indexOf(existing);
            turnos.set(index, turno);
        }
    }

    @Override
    public void delete(int id) {
        turnos.removeIf(t -> t.getIdTurno() == id);
    }

    @Override
    public List<Turno> findByVehiculo(int idVehiculo) {
        return turnos.stream().filter(t -> t.getIdVehiculo() == idVehiculo).collect(ArrayList::new, (list, t) -> list.add(t), ArrayList::addAll);
    }
}