package service;

import model.Turno;
import java.util.List;

public interface TurnoService {
    List<Turno> findAll();
    Turno findById(int id);
    void save(Turno turno);
    void update(Turno turno);
    void delete(int id);
    List<Turno> findByVehiculoId(int vehiculoId);
}