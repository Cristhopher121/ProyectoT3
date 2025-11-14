
package model;

public class RecargaTelefonica {
     private String cliente;
    private String numero;
    private String linea;
    private double monto;
    private boolean activo;

    public RecargaTelefonica(String cliente, String numero, String linea, double monto, boolean activo) {
        this.cliente = cliente;
        this.numero = numero;
        this.linea = linea;
        this.monto = monto;
        this.activo = activo;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getLinea() {
        return linea;
    }

    public void setLinea(String linea) {
        this.linea = linea;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
     @Override
     public String toString() {
        return "Recarga a " + numero + " (" + linea + ") - S/ " + monto + " [" + cliente + "]";
    }
}
