/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Distribuidor;
import service.ArchivoDistribuidor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class DistribuidorFrame extends JFrame {
     private JTextField txtNombre, txtMarca;
    private JButton btnGuardar, btnActualizar;
    private JTable tabla;
    private DefaultTableModel modelo;

    public DistribuidorFrame() {
        setTitle("Gestión de Distribuidores");
        setSize(600, 350);
        setLocationRelativeTo(null);

        txtNombre = new JTextField(12);
        txtMarca = new JTextField(10);
        btnGuardar = new JButton("Guardar");
        btnActualizar = new JButton("Actualizar");

        JPanel form = new JPanel(new GridLayout(2, 3, 5, 5));
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(btnGuardar);
        form.add(new JLabel("Marca:"));
        form.add(txtMarca);
        form.add(btnActualizar);

        modelo = new DefaultTableModel(new Object[]{"Nombre", "Marca", "Activo", "Productos IDs"}, 0);
        tabla = new JTable(modelo);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> {
            Distribuidor d = new Distribuidor(txtNombre.getText(), txtMarca.getText(), true);
            ArchivoDistribuidor.guardarDistribuidor(d);
            JOptionPane.showMessageDialog(this, "Distribuidor guardado");
            cargarTabla();
        });

        btnActualizar.addActionListener(e -> cargarTabla());
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        List<Distribuidor> lista = ArchivoDistribuidor.cargarDistribuidores();
        for (Distribuidor d : lista) {
            String ids = String.join("|", d.getProductosIds());
            modelo.addRow(new Object[]{d.getNombre(), d.getMarca(), d.isActivo(), ids});
        }
    }
}
