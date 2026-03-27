package service;

import model.Servicio;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServicioServiceImpl implements ServicioService {
    private static List<Servicio> servicios = new ArrayList<>();
    private static int nextId = 1;

    @Override
    public List<Servicio> findAll() {
        return new ArrayList<>(servicios);
    }

    @Override
    public Servicio findById(int id) {
        Optional<Servicio> servicio = servicios.stream().filter(s -> s.getId() == id).findFirst();
        return servicio.orElse(null);
    }

    @Override
    public void save(Servicio servicio) {
        servicio.setId(nextId++);
        servicios.add(servicio);
    }

    @Override
    public void update(Servicio servicio) {
        for (int i = 0; i < servicios.size(); i++) {
            if (servicios.get(i).getId() == servicio.getId()) {
                servicios.set(i, servicio);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        servicios.removeIf(s -> s.getId() == id);
    }
}