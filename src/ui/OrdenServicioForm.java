package ui;

import model.OrdenServicio;
import model.Turno;
import model.Servicio;
import service.OrdenServicioService;
import service.OrdenServicioServiceImpl;
import service.TurnoService;
import service.TurnoServiceImpl;
import service.ServicioService;
import service.ServicioServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class OrdenServicioForm extends JDialog {
    private JComboBox<Turno> turnoCombo;
    private JComboBox<Servicio> servicioCombo;
    private JSpinner cantidadSpinner;
    private JTextField precioTotalField;
    private JButton saveButton, cancelButton;
    private OrdenServicioService ordenService = new OrdenServicioServiceImpl();
    private TurnoService turnoService = new TurnoServiceImpl();
    private ServicioService servicioService = new ServicioServiceImpl();
    private OrdenServicio orden;
    private OrdenServicioView view;

    public OrdenServicioForm(OrdenServicioView view, OrdenServicio orden) {
        this.view = view;
        this.orden = orden;
        setTitle(orden == null ? "Agregar Orden de Servicio" : "Editar Orden de Servicio");
        setModal(true);
        setSize(400, 300);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Turno:"));
        turnoCombo = new JComboBox<>();
        List<Turno> turnos = turnoService.findAll();
        for (Turno t : turnos) {
            turnoCombo.addItem(t);
        }
        panel.add(turnoCombo);

        panel.add(new JLabel("Servicio:"));
        servicioCombo = new JComboBox<>();
        List<Servicio> servicios = servicioService.findAll();
        for (Servicio s : servicios) {
            servicioCombo.addItem(s);
        }
        panel.add(servicioCombo);

        panel.add(new JLabel("Cantidad:"));
        cantidadSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        panel.add(cantidadSpinner);

        panel.add(new JLabel("Precio Total:"));
        precioTotalField = new JTextField();
        panel.add(precioTotalField);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // Calculate precio total when servicio or cantidad changes
        servicioCombo.addActionListener(e -> calculatePrecioTotal());
        cantidadSpinner.addChangeListener(e -> calculatePrecioTotal());

        if (orden != null) {
            for (int i = 0; i < turnoCombo.getItemCount(); i++) {
                if (turnoCombo.getItemAt(i).getId() == orden.getTurnoId()) {
                    turnoCombo.setSelectedIndex(i);
                    break;
                }
            }
            for (int i = 0; i < servicioCombo.getItemCount(); i++) {
                if (servicioCombo.getItemAt(i).getId() == orden.getServicioId()) {
                    servicioCombo.setSelectedIndex(i);
                    break;
                }
            }
            cantidadSpinner.setValue(orden.getCantidad());
            precioTotalField.setText(String.valueOf(orden.getPrecioTotal()));
        }

        saveButton.addActionListener(e -> {
            if (orden == null) {
                orden = new OrdenServicio();
            }
            Turno selectedTurno = (Turno) turnoCombo.getSelectedItem();
            orden.setTurnoId(selectedTurno.getId());
            Servicio selectedServicio = (Servicio) servicioCombo.getSelectedItem();
            orden.setServicioId(selectedServicio.getId());
            orden.setCantidad((int) cantidadSpinner.getValue());
            orden.setPrecioTotal(Double.parseDouble(precioTotalField.getText()));
            if (orden.getId() == 0) {
                ordenService.save(orden);
            } else {
                ordenService.update(orden);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }

    private void calculatePrecioTotal() {
        Servicio selected = (Servicio) servicioCombo.getSelectedItem();
        int cantidad = (int) cantidadSpinner.getValue();
        if (selected != null) {
            double total = cantidad * selected.getPrecio();
            precioTotalField.setText(String.valueOf(total));
        }
    }
}