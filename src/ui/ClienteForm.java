package ui;

import model.Cliente;
import service.ClienteService;
import service.ClienteServiceImpl;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClienteForm extends JDialog {
    private JTextField nombreField, apellidoField, telefonoField, emailField;
    private JButton saveButton, cancelButton;
    private ClienteService clienteService = new ClienteServiceImpl();
    private Cliente cliente;
    private ClienteView view;

    public ClienteForm(ClienteView view, Cliente cliente) {
        this.view = view;
        this.cliente = cliente;
        setTitle(cliente == null ? "Agregar Cliente" : "Editar Cliente");
        setModal(true);
        setSize(300, 250);
        setLocationRelativeTo(view);

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Nombre:"));
        nombreField = new JTextField();
        panel.add(nombreField);

        panel.add(new JLabel("Apellido:"));
        apellidoField = new JTextField();
        panel.add(apellidoField);

        panel.add(new JLabel("Teléfono:"));
        telefonoField = new JTextField();
        panel.add(telefonoField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        saveButton = new JButton("Guardar");
        cancelButton = new JButton("Cancelar");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(saveButton);
        buttonPanel.add(cancelButton);

        add(panel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        if (cliente != null) {
            nombreField.setText(cliente.getNombre());
            apellidoField.setText(cliente.getApellido());
            telefonoField.setText(cliente.getTelefono());
            emailField.setText(cliente.getEmail());
        }

        saveButton.addActionListener(e -> {
            if (cliente == null) {
                cliente = new Cliente();
            }
            cliente.setNombre(nombreField.getText());
            cliente.setApellido(apellidoField.getText());
            cliente.setTelefono(telefonoField.getText());
            cliente.setEmail(emailField.getText());
            if (cliente.getId() == 0) {
                clienteService.save(cliente);
            } else {
                clienteService.update(cliente);
            }
            view.refreshTable();
            dispose();
        });

        cancelButton.addActionListener(e -> dispose());
    }
}