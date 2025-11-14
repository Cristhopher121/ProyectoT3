package service;

import model.Producto;
import model.RecargaTelefonica;
import model.VentaGeneral;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class ArchivoVenta {
    private static final String FILE = "ventas.txt";
    public static void guardarVenta(VentaGeneral v) {
        StringBuilder sbProd = new StringBuilder();
        for (Producto p : v.getProductos()) {
            if (sbProd.length() > 0) sbProd.append(",");
            sbProd.append(p.getNombre()).append("|").append(p.getId()).append("|").append(p.getMarca())
                  .append("|").append(p.getPrecio()).append("|").append(p.getCantidad());
        }
        StringBuilder sbRec = new StringBuilder();
        for (RecargaTelefonica r : v.getRecargas()) {
            if (sbRec.length() > 0) sbRec.append(",");
            sbRec.append(r.getCliente()).append("|").append(r.getNumero()).append("|").append(r.getLinea())
                 .append("|").append(r.getMonto());
        }

        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(v.getCodigo() + ";" + v.getTipoDocumento().name() + ";" + v.getFecha() + ";" + v.getTotal()
                    + ";productos:" + sbProd + ";recargas:" + sbRec + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar venta: " + e.getMessage());
        }
    }

    public static List<String> cargarLineasVenta() {
        List<String> lista = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String l;
            while ((l = br.readLine()) != null) lista.add(l);
        } catch (IOException e) {
            System.out.println("Error al leer ventas: " + e.getMessage());
        }
        return lista;
    }
}
