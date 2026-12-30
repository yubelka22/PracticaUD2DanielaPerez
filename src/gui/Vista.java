package gui;

import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;

public class Vista extends JFrame {
    JTabbedPane tabbedPane1;
    JPanel panel1;

    //zapatos
    JPanel JPanelZapato;
    JTextField txtModelo;
    JComboBox comboTipoZapato;
    JComboBox comboMarca;
    JComboBox comboProveedor;
    JComboBox comboEmpleado;
    DatePicker fechaEntrada;
    JTextField txtTalla;
    JTextField txtColor;
    JTextField txtPrecio;
    JTable zapatosTabla;
    JButton btnZapatosEliminar;
    JButton btnZapatosAnadir;
    JButton btnZapatosModificar;

    //marcas
    JPanel JPanelMarca;
    JTextField txtNombre;
    JTextField txtPais;
    JTextField txtTelefono;
    JTextField txtDescripcion;
    JTable marcasTabla;
    JButton btnMarcasEliminar;
    JButton btnMarcasAnadir;
    JButton btnMarcasModificar;

    //empleados
    JPanel JPanelEmpleado;
    JTextField txtNombreEmpleado;
    JTextField txtApellidos;
    JComboBox comboPuesto;
    DatePicker fechaContratacion;
    JTable empleadosTabla;
    JButton btnEmpleadosEliminar;
    JButton btnEmpleadosAnadir;
    JButton btnEmpleadosModificar;

    //proveedores
    JPanel JPanelProveedor;
    JTextField txtNombreProveedor;
    JTextField txtEmail;
    JTextField txtTelefonoProveedor;
    JTextField txtDireccion;
    JTable proveedoresTabla;
    JButton btnProveedoresEliminar;
    JButton btnProveedoresAnadir;
    JButton btnProveedoresModificar;
}
