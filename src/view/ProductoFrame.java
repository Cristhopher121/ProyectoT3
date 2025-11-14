/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Producto;
import service.ArchivoProducto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class ProductoFrame extends JFrame {
    private JTextField txtNombre, txtId, txtMarca, txtPrecio, txtCantidad;
    private JButton btnGuardar, btnEliminarLogico, btnActualizarTabla;
    private JTable tabla;
    private DefaultTableModel modelo;

    public ProductoFrame() {
        setTitle("Gestión de Productos");
        setSize(700, 400);
        setLocationRelativeTo(null);

        txtNombre = new JTextField(12);
        txtId = new JTextField(10);
        txtMarca = new JTextField(10);
        txtPrecio = new JTextField(8);
        txtCantidad = new JTextField(8);

        btnGuardar = new JButton("Guardar");
        btnEliminarLogico = new JButton("Eliminar lógico");
        btnActualizarTabla = new JButton("Actualizar");

        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);
        form.add(new JLabel("ID:"));
        form.add(txtId);
        form.add(new JLabel("Marca:"));
        form.add(txtMarca);
        form.add(new JLabel("Precio:"));
        form.add(txtPrecio);
        form.add(new JLabel("Cantidad:"));
        form.add(txtCantidad);
        form.add(btnGuardar);
        form.add(btnEliminarLogico);

        modelo = new DefaultTableModel(new Object[]{"Nombre", "ID", "Marca", "Precio", "Cantidad", "Activo"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnActualizarTabla, BorderLayout.SOUTH);

        btnGuardar.addActionListener(e -> {
            try {
                Producto p = new Producto(
                    txtNombre.getText(),
                    txtId.getText(),
                    txtMarca.getText(),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtCantidad.getText()),
                    true
                );
                ArchivoProducto.guardarProducto(p);
                JOptionPane.showMessageDialog(this, "Producto guardado");
                cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
            }
        });

        btnEliminarLogico.addActionListener(e -> {
            int row = tabla.getSelectedRow();
            if (row >= 0) {
                String id = (String) modelo.getValueAt(row, 1);
                List<Producto> productos = ArchivoProducto.cargarProductos();
                for (Producto p : productos) {
                    if (p.getId().equals(id)) { p.setActivo(false); break; }
                }
                ArchivoProducto.reescribirProductos(productos);
                JOptionPane.showMessageDialog(this, "Producto marcado como inactivo");
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un producto en la tabla");
            }
        });

        btnActualizarTabla.addActionListener(e -> cargarTabla());
        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Producto p : ArchivoProducto.cargarProductos()) {
            modelo.addRow(new Object[]{p.getNombre(), p.getId(), p.getMarca(), p.getPrecio(), p.getCantidad(), p.isActivo()});
        }
    }
}
