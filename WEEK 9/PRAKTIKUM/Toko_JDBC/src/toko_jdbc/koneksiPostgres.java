/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toko_jdbc;

/**
 *
 * @author ADVAN
 */
import java.sql.*;

public class koneksiPostgres {
    private static final String DB_DRIVER = "org.postgresql.Driver";
    private static final String DB_CONNECTION = "jdbc:postgresql://localhost:5432/db_toko";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "pesta16"; // Sesuaikan dengan password PostgreSQL Anda

    public static Connection getDBConnection() throws SQLException {
        Connection connection = null;
        try {
            Class.forName(DB_DRIVER);
        } catch (ClassNotFoundException exception) {
            System.out.println("Driver tidak ditemukan " + exception);
        }
        try {
            connection = DriverManager.getConnection(DB_CONNECTION, DB_USER, DB_PASSWORD);
            System.out.println("Koneksi Berhasil");
            return connection;
        } catch (SQLException exception) {
            System.out.println("Koneksi Gagal " + exception);
        }
        return connection;
    }
}
