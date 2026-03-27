package ui;

import model.Vehiculo;
import model.Cliente;
import service.VehiculoService;
import service.VehiculoServiceImpl;
import service.ClienteService;
import service.ClienteServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class VehiculoForm extends JDialog {
    private JTextField placaField, marcaField, modeloField;
    private JSpinner anioSpinner;
    private JComboBox<Cliente> clienteCombo;
    private JButton saveButton, cancelButton;
    private VehiculoService vehiculoService = new VehiculoServiceImpl();
    private ClienteService clienteService = new ClienteServiceImpl();
    private Vehiculo vehiculo;
    private VehiculoView view;

    public VehiculoForm(VehiculoView view, Vehiculo vehiculo) {
        this.view = view;
        this.vehiculo = vehiculo;
        setTitle(vehiculo == null ? "Agregar Vehículo" : "Editar Vehículo");
        setModal(true);
        setSize(350, 300);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Placa:"));
        placaField = new JTextField();
        panel.add(placaField);

        panel.add(new JLabel("Marca:"));
        marcaField = new JTextField();
        panel.add(marcaField);

        panel.add(new JLabel("Modelo:"));
        modeloField = new JTextField();
        panel.add(modeloField);

        panel.add(new JLabel("Año:"));
        anioSpinner = new JSpinner(new SpinnerNumberModel(2023, 1900, 2100, 1));
        panel.add(anioSpinner);

        panel.add(new JLabel("Cliente:"));
        clienteCombo = new JComboBox<>();
        List<Cliente> clientes = clienteService.findAll();
        for (Cliente c : clientes) {
            clienteCombo.addItem(c);
        }
        panel.add(clienteCombo);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if (vehiculo != null) {
            placaField.setText(vehiculo.getPlaca());
            marcaField.setText(vehiculo.getMarca());
            modeloField.setText(vehiculo.getModelo());
            anioSpinner.setValue(vehiculo.getAnio());
            for (int i = 0; i < clienteCombo.getItemCount(); i++) {
                if (clienteCombo.getItemAt(i).getId() == vehiculo.getClienteId()) {
                    clienteCombo.setSelectedIndex(i);
                    break;
                }
            }
        }

        saveButton.addActionListener(e -> {
            if (vehiculo == null) {
                vehiculo = new Vehiculo();
            }
            vehiculo.setPlaca(placaField.getText());
            vehiculo.setMarca(marcaField.getText());
            vehiculo.setModelo(modeloField.getText());
            vehiculo.setAnio((int) anioSpinner.getValue());
            Cliente selectedCliente = (Cliente) clienteCombo.getSelectedItem();
            vehiculo.setClienteId(selectedCliente.getId());
            if (vehiculo.getId() == 0) {
                vehiculoService.save(vehiculo);
            } else {
                vehiculoService.update(vehiculo);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }
}