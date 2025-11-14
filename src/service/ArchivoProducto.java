package service;
import model.Producto;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class ArchivoProducto {
      private static final String FILE = "productos.txt";

    public static void guardarProducto(Producto p) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(p.getNombre() + "," + p.getId() + "," + p.getMarca() + "," + p.getPrecio() + "," + p.getCantidad() + "," + p.isActivo() + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar producto: " + e.getMessage());
        }
    }

    public static List<Producto> cargarProductos() {
        List<Producto> lista = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                if (d.length >= 6) {
                    Producto p = new Producto(d[0], d[1], d[2], Double.parseDouble(d[3]), Integer.parseInt(d[4]), Boolean.parseBoolean(d[5]));
                    lista.add(p);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer productos: " + e.getMessage());
        }
        return lista;
    }

    public static void reescribirProductos(List<Producto> productos) {
        try (FileWriter fw = new FileWriter(FILE, false)) {
            for (Producto p : productos) {
                fw.write(p.getNombre() + "," + p.getId() + "," + p.getMarca() + "," + p.getPrecio() + "," + p.getCantidad() + "," + p.isActivo() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error al reescribir productos: " + e.getMessage());
        }
    }

    public static Optional<Producto> buscarPorId(String id) {
        return cargarProductos().stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}
