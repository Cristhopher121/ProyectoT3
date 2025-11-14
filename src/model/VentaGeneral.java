
package model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
public class VentaGeneral {
     private String codigo;
    private List<Producto> productos = new ArrayList<>();
    private List<RecargaTelefonica> recargas = new ArrayList<>();
    private double total;
    private LocalDate fecha;
    private TipoDocumento tipoDocumento;
    private boolean activo;

    public VentaGeneral(String codigo, TipoDocumento tipoDocumento) {
        this.codigo = codigo;
        this.tipoDocumento = tipoDocumento;
        this.fecha = LocalDate.now();
        this.activo = true;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    public List<RecargaTelefonica> getRecargas() {
        return recargas;
    }

    public void setRecargas(List<RecargaTelefonica> recargas) {
        this.recargas = recargas;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    

    public void agregarProducto(Producto p) {
        productos.add(p);
        recalcular();
    }

    public void agregarRecarga(RecargaTelefonica r) {
        recargas.add(r);
        recalcular();
    }

    public void recalcular() {
        total = 0;
        for (Producto p : productos) total += p.getPrecio() * p.getCantidad();
        for (RecargaTelefonica r : recargas) total += r.getMonto();
    }
}
