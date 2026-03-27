package service;

import model.OrdenServicio;
import java.util.List;

public interface OrdenServicioService {
    List<OrdenServicio> findAll();
    OrdenServicio findById(int id);
    void save(OrdenServicio orden);
    void update(OrdenServicio orden);
    void delete(int id);
    List<OrdenServicio> findByTurnoId(int turnoId);
}