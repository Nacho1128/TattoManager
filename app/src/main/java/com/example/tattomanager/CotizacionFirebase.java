package com.example.tattomanager;

public class CotizacionFirebase {
    private String id;
    private String cliente;
    private int tamanoCm;
    private double precioTotal;
    private double abono;
    private String fechaHora;
    private String estilo;

    public CotizacionFirebase() {
    }

    public CotizacionFirebase(String id, String cliente, int tamanoCm, double precioTotal, double abono, String fechaHora, String estilo) {
        this.id = id;
        this.cliente = cliente;
        this.tamanoCm = tamanoCm;
        this.precioTotal = precioTotal;
        this.abono = abono;
        this.fechaHora = fechaHora;
        this.estilo = estilo;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public int getTamanoCm() {
        return tamanoCm;
    }

    public void setTamanoCm(int tamanoCm) {
        this.tamanoCm = tamanoCm;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    public double getAbono() {
        return abono;
    }

    public void setAbono(double abono) {
        this.abono = abono;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}