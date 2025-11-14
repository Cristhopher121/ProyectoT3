
package model;

public class Producto {
   private String nombre;
    private String id; 
    private String marca;
    private double precio;
    private int cantidad;
    private boolean activo;

    public Producto(String nombre, String id, String marca, double precio, int cantidad, boolean activo) {
        this.nombre = nombre;
        this.id = id;
        this.marca = marca;
        this.precio = precio;
        this.cantidad = cantidad;
        this.activo = activo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    @Override
    public String toString() {
        return nombre + " [" + id + "] x" + cantidad + " = S/ " + (precio * cantidad);
    }
}
