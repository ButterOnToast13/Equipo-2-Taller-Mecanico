package com.taller.dao;

import com.taller.model.Pago;
import java.util.ArrayList;
import java.util.List;

public class PagoDAOImpl implements PagoDAO {
    private static List<Pago> pagos = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public void save(Pago pago) {
        pago.setIdPago(nextId++);
        pagos.add(pago);
    }

    @Override
    public Pago findById(int id) {
        return pagos.stream().filter(p -> p.getIdPago() == id).findFirst().orElse(null);
    }

    @Override
    public List<Pago> findAll() {
        return new ArrayList<>(pagos);
    }

    @Override
    public void update(Pago pago) {
        Pago existing = findById(pago.getIdPago());
        if (existing != null) {
            int index = pagos.indexOf(existing);
            pagos.set(index, pago);
        }
    }

    @Override
    public void delete(int id) {
        pagos.removeIf(p -> p.getIdPago() == id);
    }

    @Override
    public List<Pago> findByOrden(int idOrden) {
        return pagos.stream().filter(p -> p.getIdOrden() == idOrden).collect(ArrayList::new, (list, p) -> list.add(p), ArrayList::addAll);
    }
}