package service;
import model.Distribuidor;
import java.io.*;
import java.util.*;
public class ArchivoDistribuidor {
    private static final String FILE = "distribuidores.txt";

    public static void guardarDistribuidor(Distribuidor d) {
        String productos = String.join("|", d.getProductosIds());
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(d.getNombre() + "," + d.getMarca() + "," + d.isActivo() + "," + productos + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar distribuidor: " + e.getMessage());
        }
    }

    public static List<Distribuidor> cargarDistribuidores() {
        List<Distribuidor> lista = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String l;
            while ((l = br.readLine()) != null) {
                String[] d = l.split(",");
                if (d.length >= 3) {
                    Distribuidor dis = new Distribuidor(d[0], d[1], Boolean.parseBoolean(d[2]));
                    if (d.length >= 4 && !d[3].isEmpty()) {
                        for (String id : d[3].split("\\|")) dis.addProductoId(id);
                    }
                    lista.add(dis);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer distribuidores: " + e.getMessage());
        }
        return lista;
    }
}
