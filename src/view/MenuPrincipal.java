/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Usuario;
import javax.swing.*;
public class MenuPrincipal extends JFrame {
    public MenuPrincipal(Usuario usuario) {
        setTitle("Menú Principal - Rol: " + usuario.getRol());
        setSize(500, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnProductos = new JButton("Productos");
        JButton btnRecargas = new JButton("Recargas");
        JButton btnVentas = new JButton("Ventas");
        JButton btnDistribuidores = new JButton("Distribuidores");
        JButton btnReportes = new JButton("Reportes");
        JButton btnCerrar = new JButton("Cerrar Sesión");

        JPanel panel = new JPanel();
        panel.add(btnProductos);
        panel.add(btnRecargas);
        panel.add(btnVentas);
        panel.add(btnDistribuidores);
        panel.add(btnReportes);
        panel.add(btnCerrar);
        add(panel);

        btnProductos.addActionListener(e -> new ProductoFrame().setVisible(true));
        btnRecargas.addActionListener(e -> new RecargaFrame().setVisible(true));
        btnVentas.addActionListener(e -> new VentaFrame().setVisible(true));
        btnDistribuidores.addActionListener(e -> new DistribuidorFrame().setVisible(true));
        btnReportes.addActionListener(e -> new ReporteFrame().setVisible(true));
        btnCerrar.addActionListener(e -> {
            new Login().setVisible(true);
            dispose();
        });

        
        if (usuario.getRol().equalsIgnoreCase("vendedor")) {
            btnDistribuidores.setEnabled(false);
            btnReportes.setEnabled(false);
        } else if (usuario.getRol().equalsIgnoreCase("encargado")) {
            btnRecargas.setEnabled(false);
        }
    }
}
