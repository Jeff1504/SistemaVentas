package dao;

import models.Producto;
import utils.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO (Data Access Object) para gestionar Productos
 */
public class ProductoDAO {
    
    /**
     * Obtiene todos los productos
     */
    public List<Producto> obtenerTodos() {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM Productos WHERE estado = 1";
        
        try {
            Connection conn = ConexionBD.obtenerConexion();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Producto p = new Producto();
                p.setIdProducto(rs.getInt("idProducto"));
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setPrecioCompra(rs.getDouble("precioCompra"));
                p.setPrecioVenta(rs.getDouble("precioVenta"));
                p.setEstado(rs.getBoolean("estado"));
                productos.add(p);
            }
            rs.close();
            stmt.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return productos;
    }
    
    /**
     * Obtiene un producto por ID
     */
    public Producto obtenerPorId(int id) {
        String sql = "SELECT * FROM Productos WHERE idProducto = ?";
        Producto p = null;
        
        try {
            Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                p = new Producto();
                p.setIdProducto(rs.getInt("idProducto"));
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setPrecioCompra(rs.getDouble("precioCompra"));
                p.setPrecioVenta(rs.getDouble("precioVenta"));
                p.setEstado(rs.getBoolean("estado"));
            }
            rs.close();
            pstmt.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
    
    /**
     * Obtiene un producto por código
     */
    public Producto obtenerPorCodigo(String codigo) {
        String sql = "SELECT * FROM Productos WHERE codigo = ? AND estado = 1";
        Producto p = null;
        
        try {
            Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, codigo);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                p = new Producto();
                p.setIdProducto(rs.getInt("idProducto"));
                p.setCodigo(rs.getString("codigo"));
                p.setNombre(rs.getString("nombre"));
                p.setCantidad(rs.getInt("cantidad"));
                p.setPrecioCompra(rs.getDouble("precioCompra"));
                p.setPrecioVenta(rs.getDouble("precioVenta"));
                p.setEstado(rs.getBoolean("estado"));
            }
            rs.close();
            pstmt.close();
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }
    
    /**
     * Inserta un nuevo producto
     */
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO Productos (codigo, nombre, idCategoria, cantidad, precioCompra, precioVenta, idProveedor) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try {
            Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, p.getCodigo());
            pstmt.setString(2, p.getNombre());
            pstmt.setInt(3, p.getIdCategoria());
            pstmt.setInt(4, p.getCantidad());
            pstmt.setDouble(5, p.getPrecioCompra());
            pstmt.setDouble(6, p.getPrecioVenta());
            pstmt.setInt(7, p.getIdProveedor());
            
            int resultado = pstmt.executeUpdate();
            pstmt.close();
            return resultado > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Actualiza un producto existente
     */
    public boolean actualizar(Producto p) {
        String sql = "UPDATE Productos SET codigo = ?, nombre = ?, idCategoria = ?, cantidad = ?, " +
                    "precioCompra = ?, precioVenta = ?, idProveedor = ? WHERE idProducto = ?";
        
        try {
            Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, p.getCodigo());
            pstmt.setString(2, p.getNombre());
            pstmt.setInt(3, p.getIdCategoria());
            pstmt.setInt(4, p.getCantidad());
            pstmt.setDouble(5, p.getPrecioCompra());
            pstmt.setDouble(6, p.getPrecioVenta());
            pstmt.setInt(7, p.getIdProveedor());
            pstmt.setInt(8, p.getIdProducto());
            
            int resultado = pstmt.executeUpdate();
            pstmt.close();
            return resultado > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    /**
     * Elimina un producto (cambiar estado)
     */
    public boolean eliminar(int id) {
        String sql = "UPDATE Productos SET estado = 0 WHERE idProducto = ?";
        
        try {
            Connection conn = ConexionBD.obtenerConexion();
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            
            int resultado = pstmt.executeUpdate();
            pstmt.close();
            return resultado > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
