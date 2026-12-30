package gui;

import java.io.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.Properties;

public class Modelo {
    private String ip;
    private String user;
    private String password;
    private String adminPassword;

    public Modelo() {
        getPropValues();
    }

    private Connection conexion;

    public String getIp() {
        return ip;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }

    public String getAdminPassword() {
        return adminPassword;
    }

    void conectar() {

        try {
            conexion = DriverManager.getConnection(
                    "jdbc:mysql://"+ip+":3306/zapateriabd",user, password);
        } catch (SQLException sqle) {
            try {
                conexion = DriverManager.getConnection(
                        "jdbc:mysql://"+ip+":3306/",user, password);

                PreparedStatement statement = null;

                String code = leerFichero();
                String[] query = code.split("--");
                for (String aQuery : query) {
                    statement = conexion.prepareStatement(aQuery);
                    statement.executeUpdate();
                }
                assert statement != null;
                statement.close();

            } catch (SQLException | IOException e) {
                e.printStackTrace();
            }
        }
    }

    private String leerFichero() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("basedatos_java.sql"));
        String linea;
        StringBuilder stringBuilder = new StringBuilder();
        while ((linea = reader.readLine()) != null) {
            stringBuilder.append(linea);
            stringBuilder.append(" ");
        }
        return stringBuilder.toString();
    }

    void desconectar() {
        try {
            conexion.close();
            conexion = null;
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    void insertarMarca(String nombre, String pais, String telefono, String descripcion) {
        String sentenciaSql = "INSERT INTO marcas(nombre, pais, telefono, descripcion ) VALUES (?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, pais);
            sentencia.setString(3, telefono);
            sentencia.setString(4, descripcion);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarProveedor(String nombre, String email, String telefono, String direccion) {
        String sentenciaSql = "INSERT INTO proveedores(nombre, email, telefono, direccion) VALUES (?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, email);
            sentencia.setString(3, telefono);
            sentencia.setString(4, direccion);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarEmpleado(String nombre, String apellidos, String puesto, LocalDate fechaContratacion) {
        String sentenciaSql = "INSERT INTO empleados(nombre, apellidos, puesto, fechacontratacion) VALUES (?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setString(3, puesto);
            sentencia.setDate(4, Date.valueOf(fechaContratacion));
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void insertarZapato(String modelo, int talla, String color, float precio, String tipo,
                        LocalDate fechaEntrada, String marca, String proveedor, String empleado) {
        String sentenciaSql = "INSERT INTO zapatos(modelo, talla, color, precio, tipo, fechaentrada," +
                "idmarca, idproveedor, idempleado) VALUES (?,?,?,?,?,?,?,?,?)";
        int idMarca = Integer.valueOf(marca.split(" ")[0]);
        int idProveedor = Integer.valueOf(proveedor.split(" ")[0]);
        int idEmpleado = Integer.valueOf(empleado.split(" ")[0]);
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, modelo);
            sentencia.setInt(2, talla);
            sentencia.setString(3, color);
            sentencia.setFloat(4, precio);
            sentencia.setString(5, tipo);
            sentencia.setDate(6, Date.valueOf(fechaEntrada));
            sentencia.setInt(7, idMarca);
            sentencia.setInt(8, idProveedor);
            sentencia.setInt(9, idEmpleado);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarMarca(String nombre, String pais, String telefono, String descripcion, int idmarca) {
        String sentenciaSql = "UPDATE marcas SET nombre=?,pais=?,telefono=?,descripcion=? WHERE idmarca=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, pais);
            sentencia.setString(3, telefono);
            sentencia.setString(4, descripcion);
            sentencia.setInt(5, idmarca);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarProveedor(String nombre, String email, String telefono, String direccion, int idproveedor) {
        String sentenciaSql = "UPDATE proveedores SET nombre=?,email=?,telefono=?,direccion=? WHERE idproveedor=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, email);
            sentencia.setString(3, telefono);
            sentencia.setString(4, direccion);
            sentencia.setInt(5, idproveedor);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarEmpleado(String nombre, String apellidos, String puesto, LocalDate fechaContratacion, int idempleado) {
        String sentenciaSql = "UPDATE empleados SET nombre=?,apellidos=?,puesto=?,fechacontratacion=? WHERE idempleado=?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setString(3, puesto);
            sentencia.setDate(4, Date.valueOf(fechaContratacion));
            sentencia.setInt(5, idempleado);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarZapato(String modelo, int talla, String color, float precio, String tipo,
                         LocalDate fechaEntrada, String marca, String proveedor, String empleado, int idzapato) {
        String sentenciaSql = "UPDATE zapatos SET modelo=?,talla=?,color=?,precio=?,tipo=?,fechaentrada=?," +
                "idmarca=?,idproveedor=?,idempleado=? WHERE idzapato=?";
        int idMarca = Integer.valueOf(marca.split(" ")[0]);
        int idProveedor = Integer.valueOf(proveedor.split(" ")[0]);
        int idEmpleado = Integer.valueOf(empleado.split(" ")[0]);
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, modelo);
            sentencia.setInt(2, talla);
            sentencia.setString(3, color);
            sentencia.setFloat(4, precio);
            sentencia.setString(5, tipo);
            sentencia.setDate(6, Date.valueOf(fechaEntrada));
            sentencia.setInt(7, idMarca);
            sentencia.setInt(8, idProveedor);
            sentencia.setInt(9, idEmpleado);
            sentencia.setInt(10, idzapato);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarMarca(int idmarca) {
        String sentenciaSql = "DELETE FROM marcas WHERE idmarca = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idmarca);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarProveedor(int idproveedor) {
        String sentenciaSql = "DELETE FROM proveedores WHERE idproveedor = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idproveedor);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarEmpleado(int idempleado) {
        String sentenciaSql = "DELETE FROM empleados WHERE idempleado = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idempleado);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarZapato(int idzapato) {
        String sentenciaSql = "DELETE FROM zapatos WHERE idzapato = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idzapato);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    ResultSet consultarMarcas() throws SQLException {
        String sentenciaSql = "SELECT idmarca as 'ID', " +
                "nombre as 'Nombre', " +
                "pais as 'País', " +
                "telefono as 'Teléfono', " +
                "descripcion as 'Descripción' " +
                "FROM marcas";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }

    ResultSet consultarProveedores() throws SQLException {
        String sentenciaSql = "SELECT idproveedor as 'ID', " +
                "nombre as 'Nombre', " +
                "email as 'Email', " +
                "telefono as 'Teléfono', " +
                "direccion as 'Dirección' " +
                "FROM proveedores";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }

    ResultSet consultarEmpleados() throws SQLException {
        String sentenciaSql = "SELECT idempleado as 'ID', " +
                "nombre as 'Nombre', " +
                "apellidos as 'Apellidos', " +
                "puesto as 'Puesto', " +
                "fechacontratacion as 'Fecha de contratación' " +
                "FROM empleados";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }

    ResultSet consultarZapatos() throws SQLException {
        String sentenciaSql = "SELECT z.idzapato as 'ID', " +
                "z.modelo as 'Modelo', " +
                "z.talla as 'Talla', " +
                "z.color as 'Color', " +
                "z.precio as 'Precio', " +
                "z.tipo as 'Tipo', " +
                "z.fechaentrada as 'Fecha de entrada', " +
                "concat(m.idmarca, ' - ', m.nombre) as 'Marca', " +
                "concat(p.idproveedor, ' - ', p.nombre) as 'Proveedor', " +
                "concat(e.idempleado, ' - ', e.nombre) as 'Empleado' " +
                "FROM zapatos as z " +
                "inner join marcas as m " +
                "on m.idmarca = z.idmarca " +
                "inner join proveedores as p " +
                "on p.idproveedor = z.idproveedor " +
                "inner join empleados as e " +
                "on e.idempleado = z.idempleado";
        PreparedStatement sentencia = null;
        ResultSet resultado = null;
        sentencia = conexion.prepareStatement(sentenciaSql);
        resultado = sentencia.executeQuery();
        return resultado;
    }

    void getPropValues() {
        InputStream inputStream = null;
        try {
            Properties prop = new Properties();
            String propFileName = "config.properties";
            inputStream = new FileInputStream(propFileName);
            prop.load(inputStream);
            ip = prop.getProperty("ip");
            user = prop.getProperty("user");
            password = prop.getProperty("pass");
            adminPassword = prop.getProperty("admin");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void setPropValues(String ip, String user, String pass, String adminPass) {
        try {
            Properties prop = new Properties();
            prop.setProperty("ip", ip);
            prop.setProperty("user", user);
            prop.setProperty("pass", pass);
            prop.setProperty("admin", adminPass);
            OutputStream out = new FileOutputStream("config.properties");
            prop.store(out,null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.ip=ip;
        this.user=user;
        this.password=pass;
        this.adminPassword=adminPass;
    }

    boolean zapatoModeloYaExiste(String modelo) {
        String consulta = "SELECT existeModelo(?)";
        PreparedStatement function;
        boolean modeloExists = false;
        try {
            function = conexion.prepareStatement(consulta);
            function.setString(1, modelo);
            ResultSet rs = function.executeQuery();
            rs.next();
            modeloExists = rs.getBoolean(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return modeloExists;
    }
}