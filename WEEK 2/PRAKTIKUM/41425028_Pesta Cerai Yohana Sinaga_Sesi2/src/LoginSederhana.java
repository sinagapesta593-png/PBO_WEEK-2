
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ADVAN
 */
public class LoginSederhana {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input username dan password
        System.out.print("Masukkan username: ");
        String username = input.nextLine();

        System.out.print("Masukkan password: ");
        String password = input.nextLine();

        // Validasi: password minimal 6 karakter dan mengandung angka (regex ".*\\d.*")
        boolean isPasswordValid = password.length() >= 6 && password.matches(".*\\d.*");

        // Pengecekan kredensial login
        if (username.equals("admin") && isPasswordValid) {
            System.out.println("Login berhasil!");
        } else {
            System.out.println("Login gagal! Password tidak valid.");
        }
    }
}
    