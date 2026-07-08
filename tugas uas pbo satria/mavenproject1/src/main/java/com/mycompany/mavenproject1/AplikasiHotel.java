/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.aplikasihotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class AplikasiHotel {

    public static Connection configDB() throws SQLException {
        Connection mysqlconfig = null;
        try {
            String url = "jdbc:mysql://localhost:3306/db_hotel"; // Database Hotel
            String user = "root";
            String pass = ""; // Sesuaikan jika ada password
            
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            mysqlconfig = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.err.println("Koneksi Gagal: " + e.getMessage());
        }
        return mysqlconfig;
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new FormLogin().setVisible(true);
        });
    }
}