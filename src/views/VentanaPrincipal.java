package views;

import javax.swing.*;
import utils.ConexionBD;

/**
 * Ventana Principal del Sistema de Ventas
 */
public class VentanaPrincipal extends JFrame {
    
    private JPanel panelContenido;
    private JTabbedPane tabbedPane;
    
    public VentanaPrincipal() {
        // Configurar ventana
        setTitle("Sistema de Ventas - Java & SQL Server");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(true);
        
        // Verificar conexión
        if (ConexionBD.obtenerConexion() == null) {
            JOptionPane.showMessageDialog(this, 
                "Error: No se puede conectar a la base de datos.\n" +
                "Verifica que SQL Server esté corriendo.",
                "Error de Conexión", 
                JOptionPane.ERROR_MESSAGE);
            System.exit(0);
        }
        
        // Crear componentes
        crearComponentes();
        
        // Mostrar ventana
        setVisible(true);
    }
    
    private void crearComponentes() {
        // Panel principal
        panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        
        // Crear TabbedPane (pestañas)
        tabbedPane = new JTabbedPane();
        
        // Agregar pestañas
        tabbedPane.addTab("Inicio", crearPanelInicio());
        tabbedPane.addTab("Productos", crearPanelProductos());
        tabbedPane.addTab("Ventas", crearPanelVentas());
        tabbedPane.addTab("Clientes", crearPanelClientes());
        tabbedPane.addTab("Proveedores", crearPanelProveedores());
        tabbedPane.addTab("Reportes", crearPanelReportes());
        
        panelContenido.add(tabbedPane);
        
        // Agregar al frame
        add(panelContenido);
    }
    
    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Bienvenido al Sistema de Ventas");
        label.setFont(label.getFont().deriveFont(20f));
        panel.add(label);
        return panel;
    }
    
    private JPanel crearPanelProductos() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Gestión de Productos (En Desarrollo)");
        panel.add(label);
        return panel;
    }
    
    private JPanel crearPanelVentas() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Realizar Venta (En Desarrollo)");
        panel.add(label);
        return panel;
    }
    
    private JPanel crearPanelClientes() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Gestión de Clientes (En Desarrollo)");
        panel.add(label);
        return panel;
    }
    
    private JPanel crearPanelProveedores() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Gestión de Proveedores (En Desarrollo)");
        panel.add(label);
        return panel;
    }
    
    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Reportes de Ventas (En Desarrollo)");
        panel.add(label);
        return panel;
    }
}
