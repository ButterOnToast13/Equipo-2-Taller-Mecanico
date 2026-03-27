package ui;

import model.OrdenServicio;
import service.OrdenServicioService;
import service.OrdenServicioServiceImpl;
import service.TurnoService;
import service.TurnoServiceImpl;
import service.ServicioService;
import service.ServicioServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class OrdenServicioView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private OrdenServicioService ordenService = new OrdenServicioServiceImpl();
    private TurnoService turnoService = new TurnoServiceImpl();
    private ServicioService servicioService = new ServicioServiceImpl();

    public OrdenServicioView() {
        setTitle("Gestión de Órdenes de Servicio");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Turno", "Servicio", "Cantidad", "Precio Total"}, 0);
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
            OrdenServicioForm form = new OrdenServicioForm(this, null);
            form.setVisible(true);
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                OrdenServicio orden = ordenService.findById(id);
                OrdenServicioForm form = new OrdenServicioForm(this, orden);
                form.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione una orden para editar");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar orden?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    ordenService.delete(id);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione una orden para eliminar");
            }
        });
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        List<OrdenServicio> ordenes = ordenService.findAll();
        for (OrdenServicio o : ordenes) {
            String turno = turnoService.findById(o.getTurnoId()).toString();
            String servicio = servicioService.findById(o.getServicioId()).toString();
            tableModel.addRow(new Object[]{o.getId(), turno, servicio, o.getCantidad(), o.getPrecioTotal()});
        }
    }

    public void refreshTable() {
        loadTableData();
    }
}