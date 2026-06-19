package models;

/**
 * Clase Modelo para Proveedores
 */
public class Proveedor {
    
    private int idProveedor;
    private String nombre;
    private String ruc;
    private String email;
    private String telefono;
    private String direccion;
    private String ciudad;
    private String banco;
    private String cuentaBancaria;
    private boolean estado;
    
    // Constructor vacío
    public Proveedor() {
    }
    
    // Constructor con parámetros
    public Proveedor(int idProveedor, String nombre, String ruc) {
        this.idProveedor = idProveedor;
        this.nombre = nombre;
        this.ruc = ruc;
    }
    
    // Getters y Setters
    public int getIdProveedor() {
        return idProveedor;
    }
    
    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getRuc() {
        return ruc;
    }
    
    public void setRuc(String ruc) {
        this.ruc = ruc;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getTelefono() {
        return telefono;
    }
    
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    
    public String getCiudad() {
        return ciudad;
    }
    
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    
    public String getBanco() {
        return banco;
    }
    
    public void setBanco(String banco) {
        this.banco = banco;
    }
    
    public String getCuentaBancaria() {
        return cuentaBancaria;
    }
    
    public void setCuentaBancaria(String cuentaBancaria) {
        this.cuentaBancaria = cuentaBancaria;
    }
    
    public boolean isEstado() {
        return estado;
    }
    
    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    @Override
    public String toString() {
        return nombre + " (RUC: " + ruc + ")";
    }
}
