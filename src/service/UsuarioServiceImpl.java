package service;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioServiceImpl implements UsuarioService {
    private static List<Usuario> usuarios = new ArrayList<>();
    private static int nextId = 1;

    static {
        // Add default admin user
        Usuario admin = new Usuario(1, "admin", "admin", "admin");
        usuarios.add(admin);
        nextId = 2;
    }

    @Override
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }

    @Override
    public Usuario findById(int id) {
        Optional<Usuario> usuario = usuarios.stream().filter(u -> u.getId() == id).findFirst();
        return usuario.orElse(null);
    }

    @Override
    public void save(Usuario usuario) {
        usuario.setId(nextId++);
        usuarios.add(usuario);
    }

    @Override
    public void update(Usuario usuario) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == usuario.getId()) {
                usuarios.set(i, usuario);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        usuarios.removeIf(u -> u.getId() == id);
    }

    @Override
    public Usuario authenticate(String username, String password) {
        Optional<Usuario> usuario = usuarios.stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst();
        return usuario.orElse(null);
    }
}