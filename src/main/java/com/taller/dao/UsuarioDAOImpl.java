package com.taller.dao;

import com.taller.model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOImpl implements UsuarioDAO {
    private static List<Usuario> usuarios = new ArrayList<>();
    private static int nextId = 1;

    static {
        // Add default users
        usuarios.add(new Usuario(nextId++, "admin", "admin", "ADMIN"));
        usuarios.add(new Usuario(nextId++, "emp", "emp", "EMPLEADO"));
        usuarios.add(new Usuario(nextId++, "cons", "cons", "CONSULTOR"));
    }

    @Override
    public void save(Usuario usuario) {
        usuario.setIdUsuario(nextId++);
        usuarios.add(usuario);
    }

    @Override
    public Usuario findById(int id) {
        return usuarios.stream().filter(u -> u.getIdUsuario() == id).findFirst().orElse(null);
    }

    @Override
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }

    @Override
    public void update(Usuario usuario) {
        Usuario existing = findById(usuario.getIdUsuario());
        if (existing != null) {
            int index = usuarios.indexOf(existing);
            usuarios.set(index, usuario);
        }
    }

    @Override
    public void delete(int id) {
        usuarios.removeIf(u -> u.getIdUsuario() == id);
    }

    @Override
    public Usuario findByUsuario(String usuario) {
        return usuarios.stream().filter(u -> u.getUsuario().equals(usuario)).findFirst().orElse(null);
    }
}