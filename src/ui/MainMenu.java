package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Taller Mecánico - Menú Principal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(7, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton clienteBtn = new JButton("Gestionar Clientes");
        JButton vehiculoBtn = new JButton("Gestionar Vehículos");
        JButton turnoBtn = new JButton("Gestionar Turnos");
        JButton servicioBtn = new JButton("Gestionar Servicios");
        JButton ordenBtn = new JButton("Gestionar Órdenes de Servicio");
        JButton pagoBtn = new JButton("Gestionar Pagos");
        JButton usuarioBtn = new JButton("Gestionar Usuarios");

        panel.add(clienteBtn);
        panel.add(vehiculoBtn);
        panel.add(turnoBtn);
        panel.add(servicioBtn);
        panel.add(ordenBtn);
        panel.add(pagoBtn);
        panel.add(usuarioBtn);

        add(panel);

        clienteBtn.addActionListener(e -> new ClienteView().setVisible(true));
        vehiculoBtn.addActionListener(e -> new VehiculoView().setVisible(true));
        turnoBtn.addActionListener(e -> new TurnoView().setVisible(true));
        servicioBtn.addActionListener(e -> new ServicioView().setVisible(true));
        ordenBtn.addActionListener(e -> new OrdenServicioView().setVisible(true));
        pagoBtn.addActionListener(e -> new PagoView().setVisible(true));
        usuarioBtn.addActionListener(e -> new UsuarioView().setVisible(true));
    }
}