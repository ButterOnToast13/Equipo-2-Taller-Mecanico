package ui;

import model.Cliente;
import service.ClienteService;
import service.ClienteServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ClienteView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private ClienteService clienteService = new ClienteServiceImpl();

    public ClienteView() {
        setTitle("Gestión de Clientes");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Nombre", "Apellido", "Teléfono", "Email"}, 0);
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
            ClienteForm form = new ClienteForm(this, null);
            form.setVisible(true);
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                Cliente cliente = clienteService.findById(id);
                ClienteForm form = new ClienteForm(this, cliente);
                form.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente para editar");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar cliente?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    clienteService.delete(id);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente para eliminar");
            }
        });
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        List<Cliente> clientes = clienteService.findAll();
        for (Cliente c : clientes) {
            tableModel.addRow(new Object[]{c.getId(), c.getNombre(), c.getApellido(), c.getTelefono(), c.getEmail()});
        }
    }

    public void refreshTable() {
        loadTableData();
    }
}