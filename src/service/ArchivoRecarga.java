
package service;
import model.RecargaTelefonica;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class ArchivoRecarga {
     private static final String FILE = "recargas.txt";

   
    public static void guardarRecarga(RecargaTelefonica r) {
        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(r.getCliente() + "," + r.getNumero() + "," + r.getLinea() + "," +
                     r.getMonto() + "," + r.isActivo() + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar recarga: " + e.getMessage());
        }
    }

   
    public static List<RecargaTelefonica> cargarRecargas() {
        List<RecargaTelefonica> lista = new ArrayList<>();
        File archivo = new File(FILE);

      
        if (!archivo.exists()) {
            try {
                archivo.createNewFile();
            } catch (IOException e) {
                System.out.println("No se pudo crear el archivo: " + e.getMessage());
            }
            return lista; 
        }

    
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    RecargaTelefonica r = new RecargaTelefonica(
                        datos[0].trim(),
                        datos[1].trim(),
                        datos[2].trim(),
                        Double.parseDouble(datos[3].trim()),
                        Boolean.parseBoolean(datos[4].trim())
                    );
                    lista.add(r);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al leer recargas: " + e.getMessage());
        }

        return lista;
    }

 
    public static void reescribirRecargas(List<RecargaTelefonica> lista) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE))) {
            for (RecargaTelefonica r : lista) {
                pw.println(r.getCliente() + "," + r.getNumero() + "," + r.getLinea() + "," +
                           r.getMonto() + "," + r.isActivo());
            }
        } catch (IOException e) {
            System.out.println("Error al reescribir archivo: " + e.getMessage());
        }
    }

   
    public static void eliminarLogico(String numero) {
        List<RecargaTelefonica> lista = cargarRecargas();
        for (RecargaTelefonica r : lista) {
            if (r.getNumero().trim().equals(numero.trim()) && r.isActivo()) {
                r.setActivo(false);
            }
        }
        reescribirRecargas(lista);
    }
}
