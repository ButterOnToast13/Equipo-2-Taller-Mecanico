package ui;

import model.Usuario;
import service.UsuarioService;
import service.UsuarioServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class UsuarioView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private UsuarioService usuarioService = new UsuarioServiceImpl();

    public UsuarioView() {
        setTitle("Gestión de Usuarios");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Username", "Password", "Rol"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        addButton = new JButton("Agregar");
        editButton = new JButton("Editar");
        deleteButton = new JButton("Eliminar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        loadTableData();

        addButton.addActionListener(e -> {
            UsuarioForm form = new UsuarioForm(this, null);
            form.setVisible(true);
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                Usuario usuario = usuarioService.findById(id);
                UsuarioForm form = new UsuarioForm(this, usuario);
                form.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario para editar");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    usuarioService.delete(id);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario para eliminar");
            }
        });
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        List<Usuario> usuarios = usuarioService.findAll();
        for (Usuario u : usuarios) {
            tableModel.addRow(new Object[]{u.getId(), u.getUsername(), u.getPassword(), u.getRol()});
        }
    }

    public void refreshTable() {
        loadTableData();
    }
}