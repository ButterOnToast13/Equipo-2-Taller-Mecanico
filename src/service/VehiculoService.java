package service;

import model.Vehiculo;
import java.util.List;

public interface VehiculoService {
    List<Vehiculo> findAll();
    Vehiculo findById(int id);
    void save(Vehiculo vehiculo);
    void update(Vehiculo vehiculo);
    void delete(int id);
    List<Vehiculo> findByClienteId(int clienteId);
}