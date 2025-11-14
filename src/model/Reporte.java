package model;
import java.util.List;
public class Reporte {
    private String tipo; // ventasMarca, ventasFecha, stock, rotacion, etc.
    private String fecha;
    private List<String> datosGenerados;

    public Reporte(String tipo, String fecha, List<String> datosGenerados) {
        this.tipo = tipo;
        this.fecha = fecha;
        this.datosGenerados = datosGenerados;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public List<String> getDatosGenerados() {
        return datosGenerados;
    }

    public void setDatosGenerados(List<String> datosGenerados) {
        this.datosGenerados = datosGenerados;
    }
   
}
