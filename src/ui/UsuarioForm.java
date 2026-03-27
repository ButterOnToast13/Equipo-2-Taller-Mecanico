package ui;

import model.Usuario;
import service.UsuarioService;
import service.UsuarioServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UsuarioForm extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JComboBox<String> rolCombo;
    private JButton saveButton, cancelButton;
    private UsuarioService usuarioService = new UsuarioServiceImpl();
    private Usuario usuario;
    private UsuarioView view;

    public UsuarioForm(UsuarioView view, Usuario usuario) {
        this.view = view;
        this.usuario = usuario;
        setTitle(usuario == null ? "Agregar Usuario" : "Editar Usuario");
        setModal(true);
        setSize(300, 250);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        panel.add(new JLabel("Rol:"));
        rolCombo = new JComboBox<>(new String[]{"admin", "user"});
        panel.add(rolCombo);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if (usuario != null) {
            usernameField.setText(usuario.getUsername());
            passwordField.setText(usuario.getPassword());
            rolCombo.setSelectedItem(usuario.getRol());
        }

        saveButton.addActionListener(e -> {
            if (usuario == null) {
                usuario = new Usuario();
            }
            usuario.setUsername(usernameField.getText());
            usuario.setPassword(new String(passwordField.getPassword()));
            usuario.setRol((String) rolCombo.getSelectedItem());
            if (usuario.getId() == 0) {
                usuarioService.save(usuario);
            } else {
                usuarioService.update(usuario);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }
}