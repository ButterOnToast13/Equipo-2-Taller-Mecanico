package ui;

import model.Turno;
import service.TurnoService;
import service.TurnoServiceImpl;
import service.VehiculoService;
import service.VehiculoServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class TurnoView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private TurnoService turnoService = new TurnoServiceImpl();
    private VehiculoService vehiculoService = new VehiculoServiceImpl();

    public TurnoView() {
        setTitle("Gestión de Turnos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Fecha", "Hora", "Vehículo", "Descripción"}, 0);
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
            TurnoForm form = new TurnoForm(this, null);
            form.setVisible(true);
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                Turno turno = turnoService.findById(id);
                TurnoForm form = new TurnoForm(this, turno);
                form.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un turno para editar");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar turno?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    turnoService.delete(id);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un turno para eliminar");
            }
        });
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        List<Turno> turnos = turnoService.findAll();
        for (Turno t : turnos) {
            String vehiculo = vehiculoService.findById(t.getVehiculoId()).toString();
            tableModel.addRow(new Object[]{t.getId(), t.getFecha(), t.getHora(), vehiculo, t.getDescripcion()});
        }
    }

    public void refreshTable() {
        loadTableData();
    }
}