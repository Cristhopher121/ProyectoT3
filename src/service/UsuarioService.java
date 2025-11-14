package service;
import model.Usuario;
import java.io.*;
import java.util.*;
public class UsuarioService {
    private static final String FILE = "usuarios.txt";

    public static List<Usuario> cargarUsuarios() {
        List<Usuario> lista = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) return lista;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] d = linea.split(",");
                if (d.length >= 4) lista.add(new Usuario(d[0], d[1], d[2], d[3]));
            }
        } catch (IOException e) {
            System.out.println("Error al leer usuarios: " + e.getMessage());
        }
        return lista;
    }

    public static Usuario validarLogin(String dni, String pass) {
        for (Usuario u : cargarUsuarios()) {
            if (u.getDni().equals(dni) && u.getPassword().equals(pass)) return u;
        }
        return null;
    }
}
