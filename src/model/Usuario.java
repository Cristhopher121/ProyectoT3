
package model;

public class Usuario {
    private String nombre;
    private String dni;
    private String password;
    private String rol;

    public Usuario() {
    }

    public Usuario(String nombre, String dni, String password, String rol) {
        this.nombre = nombre;
        this.dni = dni;
        this.password = password;
        this.rol = rol;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
}
