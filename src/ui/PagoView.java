package ui;

import model.Pago;
import service.PagoService;
import service.PagoServiceImpl;
import service.OrdenServicioService;
import service.OrdenServicioServiceImpl;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class PagoView extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton, editButton, deleteButton;
    private PagoService pagoService = new PagoServiceImpl();
    private OrdenServicioService ordenService = new OrdenServicioServiceImpl();

    public PagoView() {
        setTitle("Gestión de Pagos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        tableModel = new DefaultTableModel(new Object[]{"ID", "Orden Servicio", "Fecha", "Monto", "Método"}, 0);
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
            PagoForm form = new PagoForm(this, null);
            form.setVisible(true);
        });

        editButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                Pago pago = pagoService.findById(id);
                PagoForm form = new PagoForm(this, pago);
                form.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un pago para editar");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar pago?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    pagoService.delete(id);
                    refreshTable();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un pago para eliminar");
            }
        });
    }

    public void loadTableData() {
        tableModel.setRowCount(0);
        List<Pago> pagos = pagoService.findAll();
        for (Pago p : pagos) {
            String orden = ordenService.findById(p.getOrdenServicioId()).toString();
            tableModel.addRow(new Object[]{p.getId(), orden, p.getFecha(), p.getMonto(), p.getMetodo()});
        }
    }

    public void refreshTable() {
        loadTableData();
    }
}