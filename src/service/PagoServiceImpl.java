package service;

import model.Pago;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class PagoServiceImpl implements PagoService {
    private static List<Pago> pagos = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public List<Pago> findAll() {
        return new ArrayList<>(pagos);
    }

    @Override
    public Pago findById(int id) {
        Optional<Pago> pago = pagos.stream().filter(p -> p.getId() == id).findFirst();
        return pago.orElse(null);
    }

    @Override
    public void save(Pago pago) {
        pago.setId(nextId++);
        pagos.add(pago);
    }

    @Override
    public void update(Pago pago) {
        for (int i = 0; i < pagos.size(); i++) {
            if (pagos.get(i).getId() == pago.getId()) {
                pagos.set(i, pago);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        pagos.removeIf(p -> p.getId() == id);
    }

    @Override
    public List<Pago> findByOrdenServicioId(int ordenServicioId) {
        return pagos.stream().filter(p -> p.getOrdenServicioId() == ordenServicioId).collect(Collectors.toList());
    }
}