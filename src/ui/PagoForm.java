package ui;

import model.Pago;
import model.OrdenServicio;
import service.PagoService;
import service.PagoServiceImpl;
import service.OrdenServicioService;
import service.OrdenServicioServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class PagoForm extends JDialog {
    private JComboBox<OrdenServicio> ordenCombo;
    private JTextField fechaField;
    private JSpinner montoSpinner;
    private JComboBox<String> metodoCombo;
    private JButton saveButton, cancelButton;
    private PagoService pagoService = new PagoServiceImpl();
    private OrdenServicioService ordenService = new OrdenServicioServiceImpl();
    private Pago pago;
    private PagoView view;

    public PagoForm(PagoView view, Pago pago) {
        this.view = view;
        this.pago = pago;
        setTitle(pago == null ? "Agregar Pago" : "Editar Pago");
        setModal(true);
        setSize(400, 300);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Orden Servicio:"));
        ordenCombo = new JComboBox<>();
        List<OrdenServicio> ordenes = ordenService.findAll();
        for (OrdenServicio o : ordenes) {
            ordenCombo.addItem(o);
        }
        panel.add(ordenCombo);

        panel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        fechaField = new JTextField();
        panel.add(fechaField);

        panel.add(new JLabel("Monto:"));
        montoSpinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 100000.0, 0.01));
        panel.add(montoSpinner);

        panel.add(new JLabel("Método:"));
        metodoCombo = new JComboBox<>(new String[]{"Efectivo", "Tarjeta", "Transferencia"});
        panel.add(metodoCombo);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if (pago != null) {
            for (int i = 0; i < ordenCombo.getItemCount(); i++) {
                if (ordenCombo.getItemAt(i).getId() == pago.getOrdenServicioId()) {
                    ordenCombo.setSelectedIndex(i);
                    break;
                }
            }
            fechaField.setText(pago.getFecha());
            montoSpinner.setValue(pago.getMonto());
            metodoCombo.setSelectedItem(pago.getMetodo());
        }

        saveButton.addActionListener(e -> {
            if (pago == null) {
                pago = new Pago();
            }
            OrdenServicio selectedOrden = (OrdenServicio) ordenCombo.getSelectedItem();
            pago.setOrdenServicioId(selectedOrden.getId());
            pago.setFecha(fechaField.getText());
            pago.setMonto((double) montoSpinner.getValue());
            pago.setMetodo((String) metodoCombo.getSelectedItem());
            if (pago.getId() == 0) {
                pagoService.save(pago);
            } else {
                pagoService.update(pago);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }
}