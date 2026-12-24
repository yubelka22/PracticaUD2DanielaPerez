package gui;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class Modelo {

    private String ip;
    private String user;
    private String password;
    private String adminPassword;
    private Connection conexion;

    public Modelo() {
        //getPropValues();
    }

    public void conectar() {
        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://" + ip + ":3306/zapateriabd", user, password);
        } catch (SQLException e) {
            try {
                conexion = DriverManager.getConnection(
                        "jdbc:mysql://" + ip + ":3306/", user, password);
                String sql = leerFichero("basedatos_java.sql");
                String[] sentencias = sql.split("--");
                for (String sentencia : sentencias) {
                    if (!sentencia.trim().isEmpty()) {
                        PreparedStatement ps = conexion.prepareStatement(sentencia);
                        ps.executeUpdate();
                        ps.close();
                    }
                }
                conexion.close();
                conexion = DriverManager.getConnection(
                        "jdbc:mysql://" + ip + ":3306/zapateriabd", user, password);
            } catch (SQLException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }

    private String leerFichero(String nombre) throws IOException {
        StringBuilder contenido = new StringBuilder();
        BufferedReader br = new BufferedReader(new FileReader(nombre));
        String linea;
        while ((linea = br.readLine()) != null) {
            contenido.append(linea).append("\n");
        }
        br.close();
        return contenido.toString();
    }

    public void insertarMarca(String nombre, String pais, String telefono) {
        try {
            String sql = "insert into marcas (nombre, pais, telefono) values (?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, pais);
            ps.setString(3, telefono);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificarMarca(int id, String nombre, String pais, String telefono) {
        try {
            String sql = "update marcas set nombre = ?, pais = ?, telefono = ? where idmarca = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, pais);
            ps.setString(3, telefono);
            ps.setInt(4, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void borrarMarca(int id) {
        try {
            String sql = "delete from marcas where idmarca = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet consultarMarcas() {
        try {
            String sql = "select idmarca as 'ID', nombre as 'Nombre', pais as 'País', telefono as 'Teléfono' from marcas";
            PreparedStatement ps = conexion.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void insertarProveedor(String nombre, String email, String telefono, String direccion) {
        try {
            String sql = "insert into proveedores (nombre, email, telefono, direccion) values (?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, email);
            ps.setString(3, telefono);
            ps.setString(4, direccion);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificarProveedor(int id, String nombre, String email, String telefono, String direccion) {
        try {
            String sql = "update proveedores set nombre = ?, email = ?, telefono = ?, direccion = ? where idproveedor = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, email);
            ps.setString(3, telefono);
            ps.setString(4, direccion);
            ps.setInt(5, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void borrarProveedor(int id) {
        try {
            String sql = "delete from proveedores where idproveedor = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet consultarProveedores() {
        try {
            String sql = "select idproveedor as 'ID', nombre as 'Nombre', email as 'Email', telefono as 'Teléfono', direccion as 'Dirección' from proveedores";
            PreparedStatement ps = conexion.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void insertarEmpleado(String nombre, String apellidos, String puesto, Date fechaContratacion) {
        try {
            String sql = "insert into empleados (nombre, apellidos, puesto, fechacontratacion) values (?, ?, ?, ?)";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, puesto);
            ps.setDate(4, fechaContratacion);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificarEmpleado(int id, String nombre, String apellidos, String puesto, Date fechaContratacion) {
        try {
            String sql = "update empleados set nombre = ?, apellidos = ?, puesto = ?, fechacontratacion = ? where idempleado = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apellidos);
            ps.setString(3, puesto);
            ps.setDate(4, fechaContratacion);
            ps.setInt(5, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void borrarEmpleado(int id) {
        try {
            String sql = "delete from empleados where idempleado = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet consultarEmpleados() {
        try {
            String sql = "select idempleado as 'ID', nombre as 'Nombre', apellidos as 'Apellidos', puesto as 'Puesto', fechacontratacion as 'Fecha contratación' from empleados";
            PreparedStatement ps = conexion.prepareStatement(sql);
            return ps.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
