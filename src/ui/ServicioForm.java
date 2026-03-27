package ui;

import model.Servicio;
import service.ServicioService;
import service.ServicioServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ServicioForm extends JDialog {
    private JTextField nombreField;
    private JTextArea descripcionArea;
    private JSpinner precioSpinner;
    private JButton saveButton, cancelButton;
    private ServicioService servicioService = new ServicioServiceImpl();
    private Servicio servicio;
    private ServicioView view;

    public ServicioForm(ServicioView view, Servicio servicio) {
        this.view = view;
        this.servicio = servicio;
        setTitle(servicio == null ? "Agregar Servicio" : "Editar Servicio");
        setModal(true);
        setSize(350, 300);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre:"));
        nombreField = new JTextField();
        panel.add(nombreField);

        panel.add(new JLabel("Descripción:"));
        descripcionArea = new JTextArea(3, 20);
        JScrollPane scroll = new JScrollPane(descripcionArea);
        panel.add(scroll);

        panel.add(new JLabel("Precio:"));
        precioSpinner = new JSpinner(new SpinnerNumberModel(0.0, 0.0, 10000.0, 0.01));
        panel.add(precioSpinner);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if (servicio != null) {
            nombreField.setText(servicio.getNombre());
            descripcionArea.setText(servicio.getDescripcion());
            precioSpinner.setValue(servicio.getPrecio());
        }

        saveButton.addActionListener(e -> {
            if (servicio == null) {
                servicio = new Servicio();
            }
            servicio.setNombre(nombreField.getText());
            servicio.setDescripcion(descripcionArea.getText());
            servicio.setPrecio((double) precioSpinner.getValue());
            if (servicio.getId() == 0) {
                servicioService.save(servicio);
            } else {
                servicioService.update(servicio);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }
}