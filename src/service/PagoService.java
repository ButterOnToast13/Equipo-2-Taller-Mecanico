package service;

import model.Pago;
import java.util.List;

public interface PagoService {
    List<Pago> findAll();
    Pago findById(int id);
    void save(Pago pago);
    void update(Pago pago);
    void delete(int id);
    List<Pago> findByOrdenServicioId(int ordenServicioId);
}