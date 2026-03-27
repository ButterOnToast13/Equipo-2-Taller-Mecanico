package service;

import model.Servicio;
import java.util.List;

public interface ServicioService {
    List<Servicio> findAll();
    Servicio findById(int id);
    void save(Servicio servicio);
    void update(Servicio servicio);
    void delete(int id);
}