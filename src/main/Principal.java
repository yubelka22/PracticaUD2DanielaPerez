package main;

import gui.Modelo;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Principal {
    public static void main(String[] args) {
        Modelo modelo = new Modelo();
        modelo.conectar();

        modelo.insertarMarca("Nike", "Estados Unidos", "123456789");

        try {
            ResultSet rs = modelo.consultarMarcas();
            while (rs.next()) {
                System.out.println(rs.getInt("ID") + " - " + rs.getString("Nombre") + " - " + rs.getString("País"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}