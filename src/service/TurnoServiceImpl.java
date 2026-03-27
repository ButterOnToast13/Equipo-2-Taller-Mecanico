package service;

import model.Turno;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TurnoServiceImpl implements TurnoService {
    private static List<Turno> turnos = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public List<Turno> findAll() {
        return new ArrayList<>(turnos);
    }

    @Override
    public Turno findById(int id) {
        Optional<Turno> turno = turnos.stream().filter(t -> t.getId() == id).findFirst();
        return turno.orElse(null);
    }

    @Override
    public void save(Turno turno) {
        turno.setId(nextId++);
        turnos.add(turno);
    }

    @Override
    public void update(Turno turno) {
        for (int i = 0; i < turnos.size(); i++) {
            if (turnos.get(i).getId() == turno.getId()) {
                turnos.set(i, turno);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        turnos.removeIf(t -> t.getId() == id);
    }

    @Override
    public List<Turno> findByVehiculoId(int vehiculoId) {
        return turnos.stream().filter(t -> t.getVehiculoId() == vehiculoId).collect(Collectors.toList());
    }
}