package view;

import model.RecargaTelefonica;
import service.ArchivoRecarga;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class RecargaFrame extends JFrame {
    private JTextField txtCliente, txtNumero, txtLinea, txtMonto;
    private JButton btnGuardar, btnEliminarLogico, btnActualizarTabla;
    private JTable tabla;
    private DefaultTableModel modelo;

    public RecargaFrame() {
        setTitle("Gestión de Recargas Telefónicas");
        setSize(650, 350);
        setLocationRelativeTo(null);

        
        txtCliente = new JTextField(12);
        txtNumero = new JTextField(10);
        txtLinea = new JTextField(10);
        txtMonto = new JTextField(8);

       
        btnGuardar = new JButton("Guardar");
        btnEliminarLogico = new JButton("Eliminar lógico");
        btnActualizarTabla = new JButton("Actualizar");

        
        JPanel form = new JPanel(new GridLayout(3, 4, 5, 5));
        form.add(new JLabel("Cliente:"));
        form.add(txtCliente);
        form.add(new JLabel("Número:"));
        form.add(txtNumero);
        form.add(new JLabel("Línea:"));
        form.add(txtLinea);
        form.add(new JLabel("Monto:"));
        form.add(txtMonto);
        form.add(btnGuardar);
        form.add(btnEliminarLogico);

        modelo = new DefaultTableModel(new Object[]{"Cliente", "Número", "Línea", "Monto", "Activo"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        add(form, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(btnActualizarTabla, BorderLayout.SOUTH);

        
        btnGuardar.addActionListener(e -> {
            try {
                RecargaTelefonica r = new RecargaTelefonica(
                        txtCliente.getText(),
                        txtNumero.getText(),
                        txtLinea.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        true
                );
                ArchivoRecarga.guardarRecarga(r);
                JOptionPane.showMessageDialog(this, "Recarga guardada");
                cargarTabla();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Datos inválidos: " + ex.getMessage());
            }
        });

        // Acción Eliminar lógico
        btnEliminarLogico.addActionListener(e -> {
            int row = tabla.getSelectedRow();
            if (row >= 0) {
                String numero = modelo.getValueAt(row, 1).toString().trim();
                ArchivoRecarga.eliminarLogico(numero);
                JOptionPane.showMessageDialog(this, "Recarga marcada como inactiva");
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona una recarga en la tabla");
            }
        });

        // Acción Actualizar
        btnActualizarTabla.addActionListener(e -> cargarTabla());

        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0); 
    for (RecargaTelefonica r : ArchivoRecarga.cargarRecargas()) {
        if (r.isActivo()) { 
            modelo.addRow(new Object[]{
                r.getCliente(),
                r.getNumero(),
                r.getLinea(),
                r.getMonto(),
                r.isActivo()
            });
        }
      }
    }
}
