package service;

import model.Usuario;
import java.util.List;

public interface UsuarioService {
    List<Usuario> findAll();
    Usuario findById(int id);
    void save(Usuario usuario);
    void update(Usuario usuario);
    void delete(int id);
    Usuario authenticate(String username, String password);
}