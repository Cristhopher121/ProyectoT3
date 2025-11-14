
package model;
import java.util.ArrayList;
import java.util.List;
public class Distribuidor {
     private String nombre;
    private String marca;
    private boolean activo;
    private List<String> productosIds = new ArrayList<>();

    public Distribuidor(String nombre, String marca, boolean activo) {
        this.nombre = nombre;
        this.marca = marca;
        this.activo = activo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public List<String> getProductosIds() {
        return productosIds;
    }

    public void setProductosIds(List<String> productosIds) {
        this.productosIds = productosIds;
    }
     public void addProductoId(String productoId) {
        productosIds.add(productoId);
    }
}
