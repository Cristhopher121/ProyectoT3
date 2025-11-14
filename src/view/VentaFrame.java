/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.Producto;
import model.RecargaTelefonica;
import model.TipoDocumento;
import model.VentaGeneral;
import service.ArchivoProducto;
import service.ArchivoRecarga;
import service.ArchivoVenta;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.UUID;
public class VentaFrame extends JFrame {
      private JComboBox<TipoDocumento> cboTipoDoc;
    private JButton btnAgregarProducto, btnAgregarRecarga, btnGuardarVenta;
    private JLabel lblTotal;
    private JTable tablaProd, tablaRec;
    private DefaultTableModel modeloProd, modeloRec;
    private VentaGeneral venta;

    public VentaFrame() {
        setTitle("Gestión de Ventas");
        setSize(800, 600);
        setLocationRelativeTo(null);

        cboTipoDoc = new JComboBox<>(TipoDocumento.values());
        btnAgregarProducto = new JButton("Agregar Producto");
        btnAgregarRecarga = new JButton("Agregar Recarga");
        btnGuardarVenta = new JButton("Guardar Venta");
        lblTotal = new JLabel("Total: S/ 0.00");

        JPanel top = new JPanel();
        top.add(new JLabel("Tipo de documento:"));
        top.add(cboTipoDoc);
        top.add(btnAgregarProducto);
        top.add(btnAgregarRecarga);
        top.add(btnGuardarVenta);
        top.add(lblTotal);

        modeloProd = new DefaultTableModel(new Object[]{"Nombre", "ID", "Marca", "Precio", "Cantidad"}, 0);
        modeloRec = new DefaultTableModel(new Object[]{"Cliente", "Número", "Línea", "Monto"}, 0);
        tablaProd = new JTable(modeloProd);
        tablaRec = new JTable(modeloRec);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, new JScrollPane(tablaProd), new JScrollPane(tablaRec));
        split.setDividerLocation(300);

        add(top, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);

        iniciarNuevaVenta();
         cboTipoDoc.addActionListener(e -> {
            if (venta != null) {
                venta.setTipoDocumento((TipoDocumento) cboTipoDoc.getSelectedItem());
            }
        });
        btnAgregarProducto.addActionListener(e -> seleccionarProducto());
        btnAgregarRecarga.addActionListener(e -> seleccionarRecarga());
        btnGuardarVenta.addActionListener(e -> guardarVenta());
    }

    private void iniciarNuevaVenta() {
        String codigo = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        venta = new VentaGeneral(codigo, (TipoDocumento) cboTipoDoc.getSelectedItem());
        actualizarTotal();
        modeloProd.setRowCount(0);
        modeloRec.setRowCount(0);
    }

    private void seleccionarProducto() {
        List<Producto> productos = ArchivoProducto.cargarProductos();
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay productos guardados");
            return;
        }
        String[] opciones = productos.stream().map(p -> p.getNombre() + " (" + p.getId() + ")").toArray(String[]::new);
        String sel = (String) JOptionPane.showInputDialog(this, "Selecciona un producto:", "Catálogo",
                JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
        if (sel != null) {
            String id = sel.substring(sel.indexOf("(") + 1, sel.indexOf(")"));
            Producto p = ArchivoProducto.buscarPorId(id).orElse(null);
            if (p != null) {
                String cantStr = JOptionPane.showInputDialog(this, "Cantidad:", "1");
                int cant = Integer.parseInt(cantStr);
                Producto copia = new Producto(p.getNombre(), p.getId(), p.getMarca(), p.getPrecio(), cant, true);
                venta.agregarProducto(copia);
                modeloProd.addRow(new Object[]{copia.getNombre(), copia.getId(), copia.getMarca(), copia.getPrecio(), copia.getCantidad()});
                actualizarTotal();
            }
        }
    }

    private void seleccionarRecarga() {
         List<RecargaTelefonica> recargas = ArchivoRecarga.cargarRecargas();
    List<RecargaTelefonica> activas = recargas.stream()
        .filter(RecargaTelefonica::isActivo)
        .toList();
    if (activas.isEmpty()) {
        JOptionPane.showMessageDialog(this, "No hay recargas activas disponibles");
        return;
    }
    String[] opciones = activas.stream()
        .map(r -> r.getNumero() + " (" + r.getLinea() + ")")
        .toArray(String[]::new);

    String sel = (String) JOptionPane.showInputDialog(this, "Selecciona una recarga:", "Catálogo",
            JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);

    if (sel != null) {
        String numero = sel.substring(0, sel.indexOf(" "));
        RecargaTelefonica rSel = activas.stream()
            .filter(r -> r.getNumero().equals(numero))
            .findFirst()
            .orElse(null);

        if (rSel != null) {
            RecargaTelefonica copia = new RecargaTelefonica(
                rSel.getCliente(),
                rSel.getNumero(),
                rSel.getLinea(),
                rSel.getMonto(),
                true
            );
            venta.agregarRecarga(copia);
            modeloRec.addRow(new Object[]{
                copia.getCliente(), copia.getNumero(), copia.getLinea(), copia.getMonto()
            });
            actualizarTotal();
            }
        }
    }

    private void guardarVenta() {
       venta.recalcular();
        venta.setTipoDocumento((TipoDocumento) cboTipoDoc.getSelectedItem());
    ArchivoVenta.guardarVenta(venta);

      String mensaje = switch (venta.getTipoDocumento()) {
            case FACTURA -> "Factura generada";
            case BOLETA -> "Boleta generada";
        };

        JOptionPane.showMessageDialog(this,
                mensaje + "\nCódigo: " + venta.getCodigo() +
                "\nTotal: S/ " + venta.getTotal());

        iniciarNuevaVenta();
    }

    private void actualizarTotal() {
        lblTotal.setText(String.format("Total: S/ %.2f", venta.getTotal()));
    }
}
