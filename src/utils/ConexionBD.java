package utils;

import java.sql.*;

/**
 * Clase para gestionar la conexión con SQL Server
 */
public class ConexionBD {
    
    // Configuración de la conexión
    private static final String SERVIDOR = "localhost";
    private static final String PUERTO = "1433";
    private static final String BASE_DATOS = "SistemaVentas";
    private static final String USUARIO = "sa";
    private static final String CONTRASEÑA = "tu_contraseña"; // CAMBIAR ESTO
    
    private static Connection conexion = null;
    
    /**
     * Obtiene la conexión a la base de datos
     */
    public static Connection obtenerConexion() {
        try {
            // Cargar driver de SQL Server
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Crear URL de conexión
            String url = "jdbc:sqlserver://" + SERVIDOR + ":" + PUERTO + 
                        ";databaseName=" + BASE_DATOS + 
                        ";user=" + USUARIO + 
                        ";password=" + CONTRASEÑA + 
                        ";encrypt=true;trustServerCertificate=true";
            
            // Establecer conexión
            conexion = DriverManager.getConnection(url);
            System.out.println("✓ Conexión exitosa a la base de datos");
            return conexion;
            
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Error: Driver SQL Server no encontrado");
            System.err.println("Descarga: https://github.com/Microsoft/mssql-jdbc");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("✗ Error al conectar a la base de datos");
            System.err.println("Verifica que SQL Server esté corriendo y los datos sean correctos");
            e.printStackTrace();
        }
        return null;
    }
    
    /**
     * Cierra la conexión
     */
    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
                System.out.println("✓ Conexión cerrada");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Verifica si hay conexión activa
     */
    public static boolean verificarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
