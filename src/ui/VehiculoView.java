package ui;

import model.Vehiculo;
import service.VehiculoService;
import service.VehiculoServiceImpl;
import service.ClienteService;
import service.ClienteServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class VehiculoView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private VehiculoService vehiculoService = new VehiculoServiceImpl();
    private ClienteService clienteService = new ClienteServiceImpl();

    public VehiculoView() {
        setTitle("Gestión de Vehículos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Placa", "Marca", "Modelo", "Año", "Cliente"}, 0);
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
            VehiculoForm form = new VehiculoForm(this, null);
            form.setVisible(true);
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                Vehiculo vehiculo = vehiculoService.findById(id);
                VehiculoForm form = new VehiculoForm(this, vehiculo);
                form.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un vehículo para editar");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar vehículo?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    vehiculoService.delete(id);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un vehículo para eliminar");
            }
        });
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        List<Vehiculo> vehiculos = vehiculoService.findAll();
        for (Vehiculo v : vehiculos) {
            String cliente = clienteService.findById(v.getClienteId()).toString();
            tableModel.addRow(new Object[]{v.getId(), v.getPlaca(), v.getMarca(), v.getModelo(), v.getAnio(), cliente});
        }
    }

    public void refreshTable() {
        loadTableData();
    }
}