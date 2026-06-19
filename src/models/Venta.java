package models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Modelo para Ventas
 */
public class Venta {
    
    private int idVenta;
    private int numeroVenta;
    private Cliente cliente;
    private Usuario vendedor;
    private LocalDateTime fechaVenta;
    private double subtotal;
    private double igv;
    private double total;
    private String metodoPago;
    private String comprobante;
    private String numeroComprobante;
    private String estado;
    private String observaciones;
    private List<DetalleVenta> detalles;
    
    // Constructor vacío
    public Venta() {
        this.detalles = new ArrayList<>();
        this.igv = 0.18; // 18% IGV en Perú
    }
    
    // Constructor con parámetros básicos
    public Venta(int numeroVenta, Cliente cliente, Usuario vendedor) {
        this();
        this.numeroVenta = numeroVenta;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.fechaVenta = LocalDateTime.now();
        this.estado = "Finalizado";
    }
    
    // Getters y Setters
    public int getIdVenta() {
        return idVenta;
    }
    
    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
    
    public int getNumeroVenta() {
        return numeroVenta;
    }
    
    public void setNumeroVenta(int numeroVenta) {
        this.numeroVenta = numeroVenta;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public Usuario getVendedor() {
        return vendedor;
    }
    
    public void setVendedor(Usuario vendedor) {
        this.vendedor = vendedor;
    }
    
    public LocalDateTime getFechaVenta() {
        return fechaVenta;
    }
    
    public void setFechaVenta(LocalDateTime fechaVenta) {
        this.fechaVenta = fechaVenta;
    }
    
    public double getSubtotal() {
        return subtotal;
    }
    
    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
    
    public double getIgv() {
        return igv;
    }
    
    public void setIgv(double igv) {
        this.igv = igv;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public String getMetodoPago() {
        return metodoPago;
    }
    
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public String getComprobante() {
        return comprobante;
    }
    
    public void setComprobante(String comprobante) {
        this.comprobante = comprobante;
    }
    
    public String getNumeroComprobante() {
        return numeroComprobante;
    }
    
    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public String getObservaciones() {
        return observaciones;
    }
    
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
    
    public List<DetalleVenta> getDetalles() {
        return detalles;
    }
    
    public void setDetalles(List<DetalleVenta> detalles) {
        this.detalles = detalles;
    }
    
    /**
     * Agrega un detalle a la venta
     */
    public void agregarDetalle(DetalleVenta detalle) {
        this.detalles.add(detalle);
    }
    
    /**
     * Calcula el subtotal, IGV y total
     */
    public void calcularTotales() {
        this.subtotal = 0;
        for (DetalleVenta detalle : detalles) {
            this.subtotal += detalle.getSubtotal();
        }
        this.igv = this.subtotal * 0.18; // 18% de IGV
        this.total = this.subtotal + this.igv;
    }
}
