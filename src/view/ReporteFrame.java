package view;

import service.ArchivoVenta;

import javax.swing.*;
import java.awt.*;
import java.util.List;
public class ReporteFrame extends JFrame {
     private JComboBox<String> cboTipo;
    private JButton btnGenerar;
    private JTextArea txtResultado;

    public ReporteFrame() {
        setTitle("Reportes");
        setSize(700, 450);
        setLocationRelativeTo(null);

        
        cboTipo = new JComboBox<>(new String[]{
                "Ventas por marca",
                "Ventas por fecha",
                "Listado bruto"
        });

        btnGenerar = new JButton("Generar");
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);

        // Panel superior
        JPanel top = new JPanel();
        top.add(new JLabel("Tipo:"));
        top.add(cboTipo);
        top.add(btnGenerar);

        add(top, BorderLayout.NORTH);
        add(new JScrollPane(txtResultado), BorderLayout.CENTER);


        btnGenerar.addActionListener(e -> generar());
    }

    private void generar() {
        String tipo = (String) cboTipo.getSelectedItem();
        List<String> ventas = ArchivoVenta.cargarLineasVenta();
        StringBuilder sb = new StringBuilder();

        if (tipo.equals("Listado bruto")) {
            for (String v : ventas) sb.append(v).append("\n");

        } else if (tipo.equals("Ventas por fecha")) {
            ventas.stream().sorted().forEach(v -> sb.append(v).append("\n"));

        } else if (tipo.equals("Ventas por marca")) {
            for (String v : ventas) {
                if (v.contains("productos:")) {
                    String seccionProd = v.substring(v.indexOf("productos:") + 10, v.indexOf(";recargas:"));
                    String[] items = seccionProd.split(",");
                    for (String it : items) {
                        String[] campos = it.split("\\|");
                        if (campos.length >= 3) {
                            String marca = campos[2];
                            sb.append("Marca ").append(marca).append(" -> ").append(it).append("\n");
                        }
                    }
                }
            }
        }

        txtResultado.setText(sb.toString());
    }
}
