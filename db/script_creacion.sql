-- =====================================================
-- SCRIPT CREACION BASE DE DATOS - SQL SERVER 2019
-- Sistema de Ventas
-- =====================================================

-- Crear Base de Datos
CREATE DATABASE SistemaVentas;
GO

USE SistemaVentas;
GO

-- =====================================================
-- TABLA: USUARIOS
-- =====================================================
CREATE TABLE Usuarios (
    idUsuario INT PRIMARY KEY IDENTITY(1,1),
    nombre VARCHAR(100) NOT NULL,
    usuario VARCHAR(50) UNIQUE NOT NULL,
    contraseña VARCHAR(100) NOT NULL,
    rol VARCHAR(50) NOT NULL, -- 'Vendedor', 'Administrador', 'Gerente'
    email VARCHAR(100),
    estado BIT DEFAULT 1,
    fechaCreacion DATETIME DEFAULT GETDATE()
);

-- =====================================================
-- TABLA: CLIENTES
-- =====================================================
CREATE TABLE Clientes (
    idCliente INT PRIMARY KEY IDENTITY(1,1),
    nombre VARCHAR(100) NOT NULL,
    dni VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(100),
    telefono VARCHAR(20),
    direccion VARCHAR(200),
    ciudad VARCHAR(100),
    fechaRegistro DATETIME DEFAULT GETDATE(),
    estado BIT DEFAULT 1
);

-- =====================================================
-- TABLA: PROVEEDORES
-- =====================================================
CREATE TABLE Proveedores (
    idProveedor INT PRIMARY KEY IDENTITY(1,1),
    nombre VARCHAR(100) NOT NULL,
    ruc VARCHAR(20) UNIQUE NOT NULL,
    email VARCHAR(100),
    telefono VARCHAR(20),
    direccion VARCHAR(200),
    ciudad VARCHAR(100),
    banco VARCHAR(50),
    cuentaBancaria VARCHAR(50),
    fechaRegistro DATETIME DEFAULT GETDATE(),
    estado BIT DEFAULT 1
);

-- =====================================================
-- TABLA: CATEGORIAS
-- =====================================================
CREATE TABLE Categorias (
    idCategoria INT PRIMARY KEY IDENTITY(1,1),
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(255),
    estado BIT DEFAULT 1
);

-- =====================================================
-- TABLA: PRODUCTOS
-- =====================================================
CREATE TABLE Productos (
    idProducto INT PRIMARY KEY IDENTITY(1,1),
    codigo VARCHAR(50) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    idCategoria INT,
    cantidad INT NOT NULL DEFAULT 0,
    precioCompra DECIMAL(10,2),
    precioVenta DECIMAL(10,2) NOT NULL,
    idProveedor INT,
    fechaIngreso DATETIME DEFAULT GETDATE(),
    estado BIT DEFAULT 1,
    FOREIGN KEY (idCategoria) REFERENCES Categorias(idCategoria),
    FOREIGN KEY (idProveedor) REFERENCES Proveedores(idProveedor)
);

-- =====================================================
-- TABLA: VENTAS (Cabecera)
-- =====================================================
CREATE TABLE Ventas (
    idVenta INT PRIMARY KEY IDENTITY(1,1),
    numeroVenta INT UNIQUE NOT NULL,
    idCliente INT NOT NULL,
    idUsuario INT NOT NULL,
    fechaVenta DATETIME DEFAULT GETDATE(),
    subtotal DECIMAL(10,2) DEFAULT 0,
    igv DECIMAL(10,2) DEFAULT 0,
    total DECIMAL(10,2) DEFAULT 0,
    metodoPago VARCHAR(50) NOT NULL, -- 'Efectivo', 'Tarjeta', 'Cheque', 'Transferencia'
    comprobante VARCHAR(50) NOT NULL, -- 'Boleta', 'Factura'
    numeroComprobante VARCHAR(50),
    estado VARCHAR(20) DEFAULT 'Finalizado', -- 'Finalizado', 'Pendiente', 'Cancelado'
    observaciones VARCHAR(255),
    FOREIGN KEY (idCliente) REFERENCES Clientes(idCliente),
    FOREIGN KEY (idUsuario) REFERENCES Usuarios(idUsuario)
);

-- =====================================================
-- TABLA: DETALLES VENTAS
-- =====================================================
CREATE TABLE DetalleVentas (
    idDetalle INT PRIMARY KEY IDENTITY(1,1),
    idVenta INT NOT NULL,
    idProducto INT NOT NULL,
    cantidad INT NOT NULL,
    precioUnitario DECIMAL(10,2) NOT NULL,
    subtotal DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idVenta) REFERENCES Ventas(idVenta),
    FOREIGN KEY (idProducto) REFERENCES Productos(idProducto)
);

-- =====================================================
-- TABLA: AUDITORIA
-- =====================================================
CREATE TABLE Auditoria (
    idAuditoria INT PRIMARY KEY IDENTITY(1,1),
    idUsuario INT,
    tabla VARCHAR(50) NOT NULL,
    accion VARCHAR(50) NOT NULL, -- 'INSERT', 'UPDATE', 'DELETE'
    fechaAccion DATETIME DEFAULT GETDATE(),
    detalles VARCHAR(MAX),
    FOREIGN KEY (idUsuario) REFERENCES Usuarios(idUsuario)
);

-- =====================================================
-- ÍNDICES PARA OPTIMIZACION
-- =====================================================
CREATE INDEX idx_cliente_dni ON Clientes(dni);
CREATE INDEX idx_producto_codigo ON Productos(codigo);
CREATE INDEX idx_venta_fecha ON Ventas(fechaVenta);
CREATE INDEX idx_usuario_login ON Usuarios(usuario);

-- =====================================================
-- DATOS DE EJEMPLO
-- =====================================================

-- Usuarios
INSERT INTO Usuarios (nombre, usuario, contraseña, rol, email) VALUES
('Admin Principal', 'admin', 'admin123', 'Administrador', 'admin@sistema.com'),
('Juan Pérez', 'juan', 'juan123', 'Vendedor', 'juan@sistema.com'),
('María García', 'maria', 'maria123', 'Vendedor', 'maria@sistema.com'),
('Carlos López', 'carlos', 'carlos123', 'Gerente', 'carlos@sistema.com');

-- Clientes
INSERT INTO Clientes (nombre, dni, email, telefono, direccion, ciudad) VALUES
('Juan Doe', '12345678', 'juan@email.com', '987654321', 'Calle Principal 123', 'Lima'),
('María González', '87654321', 'maria@email.com', '987654322', 'Av. Secundaria 456', 'Lima'),
('Pedro Rodríguez', '11111111', 'pedro@email.com', '987654323', 'Jr. Tercera 789', 'Arequipa');

-- Categorias
INSERT INTO Categorias (nombre, descripcion) VALUES
('Electrónica', 'Productos electrónicos en general'),
('Accesorios', 'Accesorios para computadoras'),
('Periféricos', 'Periféricos de computadora'),
('Software', 'Licencias de software');

-- Proveedores
INSERT INTO Proveedores (nombre, ruc, email, telefono, direccion, ciudad) VALUES
('Tech Supplier S.A.', '20123456789', 'contacto@techsupplier.com', '511234567', 'Av. Industrial 100', 'Lima'),
('Global Imports S.A.C.', '20987654321', 'ventas@globalimports.com', '511234568', 'Jr. Comercio 200', 'Lima');

-- Productos
INSERT INTO Productos (codigo, nombre, idCategoria, cantidad, precioCompra, precioVenta, idProveedor) VALUES
('P001', 'Laptop Dell', 1, 10, 1500, 2500, 1),
('P002', 'Mouse Logitech', 3, 50, 15, 35, 1),
('P003', 'Teclado Mecánico', 3, 30, 80, 150, 2),
('P004', 'Monitor LG 24"', 1, 8, 800, 1200, 1),
('P005', 'Cable USB-C', 2, 100, 5, 15, 2),
('P006', 'Auriculares Sony', 2, 20, 60, 120, 1),
('P007', 'Webcam Logitech', 3, 15, 50, 100, 1),
('P008', 'Mochila para Laptop', 2, 25, 30, 70, 2);

GO

PRINT 'Base de Datos creada exitosamente!';
