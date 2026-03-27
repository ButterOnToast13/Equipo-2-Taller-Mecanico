package ui;

import model.Turno;
import model.Vehiculo;
import service.TurnoService;
import service.TurnoServiceImpl;
import service.VehiculoService;
import service.VehiculoServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class TurnoForm extends JDialog {
    private JTextField fechaField, horaField;
    private JTextArea descripcionArea;
    private JComboBox<Vehiculo> vehiculoCombo;
    private JButton saveButton, cancelButton;
    private TurnoService turnoService = new TurnoServiceImpl();
    private VehiculoService vehiculoService = new VehiculoServiceImpl();
    private Turno turno;
    private TurnoView view;

    public TurnoForm(TurnoView view, Turno turno) {
        this.view = view;
        this.turno = turno;
        setTitle(turno == null ? "Agregar Turno" : "Editar Turno");
        setModal(true);
        setSize(400, 350);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Fecha (YYYY-MM-DD):"));
        fechaField = new JTextField();
        panel.add(fechaField);

        panel.add(new JLabel("Hora (HH:MM):"));
        horaField = new JTextField();
        panel.add(horaField);

        panel.add(new JLabel("Vehículo:"));
        vehiculoCombo = new JComboBox<>();
        List<Vehiculo> vehiculos = vehiculoService.findAll();
        for (Vehiculo v : vehiculos) {
            vehiculoCombo.addItem(v);
        }
        panel.add(vehiculoCombo);

        panel.add(new JLabel("Descripción:"));
        descripcionArea = new JTextArea(3, 20);
        JScrollPane scroll = new JScrollPane(descripcionArea);
        panel.add(scroll);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if (turno != null) {
            fechaField.setText(turno.getFecha());
            horaField.setText(turno.getHora());
            descripcionArea.setText(turno.getDescripcion());
            for (int i = 0; i < vehiculoCombo.getItemCount(); i++) {
                if (vehiculoCombo.getItemAt(i).getId() == turno.getVehiculoId()) {
                    vehiculoCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        saveButton.addActionListener(e -> {
            if (turno == null) {
                turno = new Turno();
            }
            turno.setFecha(fechaField.getText());
            turno.setHora(horaField.getText());
            turno.setDescripcion(descripcionArea.getText());
            Vehiculo selectedVehiculo = (Vehiculo) vehiculoCombo.getSelectedItem();
            turno.setVehiculoId(selectedVehiculo.getId());
            if (turno.getId() == 0) {
                turnoService.save(turno);
            } else {
                turnoService.update(turno);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }
}