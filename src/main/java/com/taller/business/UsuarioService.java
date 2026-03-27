package com.taller.business;

import com.taller.dao.UsuarioDAO;
import com.taller.dao.UsuarioDAOImpl;
import com.taller.model.Usuario;

public class UsuarioService {
    private UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    public Usuario autenticar(String usuario, String contraseña) {
        Usuario user = usuarioDAO.findByUsuario(usuario);
        if (user != null && user.getContraseña().equals(contraseña)) {
            return user;
        }
        return null;
    }
}