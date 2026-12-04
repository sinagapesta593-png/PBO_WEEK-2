/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425028;

/**
 *
 * @author ADVAN
 */
import java.util.*;
import java.io.*;

public class FileIOExample {

    // Method main sebagai titik awal program.
    public static void main(String[] args) {

        // Menentukan nama file untuk menyimpan data.
        String inputFile = "data.txt";

        // Menentukan nama file untuk menyimpan hasil proses.
        String outputFile = "output.txt";

        // Menulis data ke file.
        writeToFile(inputFile);

        // Membaca data dari file.
        readFromFile(inputFile);

        // Memproses data dan menulis hasilnya ke file baru.
        processFile(inputFile, outputFile);

        // MODIFIKASI 2:
        // Memanggil method untuk menghitung rata-rata usia.
        calculateAverageAge(inputFile);
    }

    // Method untuk menulis data ke dalam file.
    public static void writeToFile(String filename) {

        // MODIFIKASI 3:
        // Parameter true digunakan agar data baru ditambahkan
        // tanpa menghapus data yang sudah ada sebelumnya.
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filename, true))) {

            // Menambahkan data Alice ke file.
            writer.write("Alice,25,Computer Science");
            writer.newLine();

            // Menambahkan data Bob ke file.
            writer.write("Bob,30,Mathematics");
            writer.newLine();

            // Menambahkan data Charlie ke file.
            writer.write("Charlie,22,Physics");
            writer.newLine();

            // Menambahkan data Diana ke file.
            writer.write("Diana,28,Chemistry");
            writer.newLine();

            // Menampilkan pesan jika penulisan berhasil.
            System.out.println("Data berhasil ditambahkan ke " + filename);

        } catch (IOException e) {

            // Menangani kesalahan ketika menulis file.
            System.out.println("Error writing file: " + e.getMessage());
        }
    }

    // Method untuk membaca isi file.
    public static void readFromFile(String filename) {

        // Menampilkan judul proses membaca file.
        System.out.println("\n=== MEMBACA FILE ===");

        // Membuka file dan membaca isinya.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(filename))) {

            // Variabel untuk menampung setiap baris file.
            String line;

            // Menghitung nomor baris.
            int lineNumber = 1;

            // Membaca file selama masih terdapat baris.
            while ((line = reader.readLine()) != null) {

                // Menampilkan nomor dan isi baris.
                System.out.println("Line " + lineNumber + ": " + line);

                // Menambahkan nomor baris.
                lineNumber++;
            }

            // Menampilkan pesan jika pembacaan berhasil.
            System.out.println("File berhasil dibaca");

        } catch (FileNotFoundException e) {

            // Menangani kondisi file tidak ditemukan.
            System.out.println("File tidak ditemukan: " + e.getMessage());

        } catch (IOException e) {

            // Menangani kesalahan saat membaca file.
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Method untuk memproses isi file.
    public static void processFile(String inputFile, String outputFile) {

        // Menampilkan judul proses file.
        System.out.println("\n=== MEMPROSES FILE ===");

        // Membaca file input dan menulis hasil ke file output.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(
                new FileWriter(outputFile))) {

            // Variabel untuk menampung setiap baris.
            String line;

            // Menulis judul kolom ke file output.
            writer.write("NAME,AGE,MAJOR,STATUS");
            writer.newLine();

            // Membaca setiap baris dari file input.
            while ((line = reader.readLine()) != null) {

                // Memisahkan data berdasarkan tanda koma.
                String[] data = line.split(",");

                // Memeriksa apakah data memiliki tiga bagian.
                if (data.length != 3) {

                    // Menampilkan pesan jika format data salah.
                    System.out.println("Format data tidak valid: " + line);

                    // Melanjutkan ke baris berikutnya.
                    continue;
                }

                // Mengambil nama dan mengubahnya menjadi huruf besar.
                String name = data[0].toUpperCase();

                // MODIFIKASI 1:
                // Menangani kesalahan jika usia bukan angka.
                try {

                    // Mengubah data usia dari String menjadi Integer.
                    int age = Integer.parseInt(data[1].trim());

                    // Mengambil jurusan.
                    String major = data[2];

                    // Menentukan status berdasarkan usia.
                    String status = (age > 25)
                            ? "GRADUATE" : "UNDERGRADUATE";

                    // Membuat data hasil proses.
                    String processedLine = String.format(
                            "%s,%d,%s,%s", name, age, major, status);

                    // Menulis hasil proses ke file output.
                    writer.write(processedLine);
                    writer.newLine();

                    // Menampilkan hasil proses.
                    System.out.println("Processed: " + processedLine);

                } catch (NumberFormatException e) {

                    // Menangani kesalahan jika usia bukan angka.
                    System.out.println(
                            "Usia harus berupa angka pada data: " + line);
                }
            }

            // Menampilkan pesan jika proses selesai.
            System.out.println(
                    "File berhasil diproses dan disimpan sebagai "
                            + outputFile);

        } catch (IOException e) {

            // Menangani kesalahan saat membaca atau menulis file.
            System.out.println("Error processing file: " + e.getMessage());
        }
    }

    // MODIFIKASI 2:
    // METHOD UNTUK MENGHITUNG RATA-RATA USIA

    public static void calculateAverageAge(String filename) {

        // Menyimpan total seluruh usia.
        int totalAge = 0;

        // Menghitung jumlah data usia yang valid.
        int count = 0;

        // Membuka file untuk dibaca.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(filename))) {

            // Variabel untuk menampung setiap baris.
            String line;

            // Membaca setiap baris file.
            while ((line = reader.readLine()) != null) {

                // Memisahkan data berdasarkan tanda koma.
                String[] data = line.split(",");

                // Memeriksa apakah data memiliki tiga bagian.
                if (data.length != 3) {
                    continue;
                }

                // Menangani kesalahan konversi usia.
                try {

                    // Mengubah data usia menjadi integer.
                    int age = Integer.parseInt(data[1].trim());

                    // Menambahkan usia ke total.
                    totalAge += age;

                    // Menambah jumlah data yang valid.
                    count++;

                } catch (NumberFormatException e) {

                    // Menampilkan pesan jika usia bukan angka.
                    System.out.println(
                            "Data usia tidak valid: " + data[1]);
                }
            }

            // Memastikan terdapat data yang dapat dihitung.
            if (count > 0) {

                // Menghitung rata-rata usia.
                double average = (double) totalAge / count;

                // Menampilkan hasil rata-rata usia.
                System.out.println("\n=== RATA-RATA USIA ===");
                System.out.println("Total usia: " + totalAge);
                System.out.println("Jumlah data: " + count);
                System.out.println("Rata-rata usia: " + average);

            } else {

                // Menampilkan pesan jika tidak ada data valid.
                System.out.println("Tidak ada data usia yang valid.");
            }

        } catch (FileNotFoundException e) {

            // Menangani kondisi file tidak ditemukan.
            System.out.println("File tidak ditemukan: " + e.getMessage());

        } catch (IOException e) {

            // Menangani kesalahan ketika membaca file.
            System.out.println("Error menghitung rata-rata: "
                    + e.getMessage());
        }
    }
}

/*
    
* JAWABAN PERTANYAAN PRAKTIKUM BAGIAN 2

1. Apa keuntungan menggunakan try-with-resources?

Jawaban:

Try-with-resources merupakan fitur Java yang digunakan
untuk mengelola resource seperti file secara otomatis.

Keuntungannya:
- File akan ditutup secara otomatis setelah digunakan.
- Tidak perlu menulis perintah close() secara manual.
- Mengurangi risiko resource tidak tertutup.
- Membuat kode lebih sederhana dan mudah dibaca.


2. Mengapa perlu menangani FileNotFoundException dan
   IOException secara terpisah?

Jawaban:

Karena kedua exception tersebut memiliki penyebab
kesalahan yang berbeda.

FileNotFoundException terjadi ketika file yang ingin
dibaca tidak ditemukan atau tidak dapat dibuka.

IOException merupakan kesalahan umum yang terjadi
ketika proses membaca atau menulis file mengalami
masalah.

Dengan menangani keduanya secara terpisah, kita dapat
menampilkan pesan kesalahan yang lebih jelas sesuai
dengan masalah yang terjadi.


3. Apa yang terjadi jika file data.txt sudah ada
   sebelum program dijalankan?

Jawaban:

Pada kode awal, penggunaan FileWriter(filename)
akan menimpa isi file lama ketika file dibuka untuk
ditulis.

Jika file belum tersedia, Java akan membuat file baru.

Pada modifikasi praktikum ini, FileWriter menggunakan
parameter true, yaitu FileWriter(filename, true).

Dengan parameter tersebut, data baru akan ditambahkan
di akhir file tanpa menghapus data sebelumnya.


* PENJELASAN MODIFIKASI

MODIFIKASI 1:
Menambahkan exception handling NumberFormatException.

Kode yang ditambahkan:

try {
    int age = Integer.parseInt(data[1].trim());
} catch (NumberFormatException e) {
    System.out.println("Usia harus berupa angka");
}

Penjelasan:

- Integer.parseInt() digunakan untuk mengubah String
  menjadi bilangan bulat.
- NumberFormatException terjadi jika data usia bukan
  angka yang valid.
- catch digunakan untuk menangani kesalahan tersebut.
- Program dapat melanjutkan pemrosesan baris berikutnya.


MODIFIKASI 2:
Membuat method untuk menghitung rata-rata usia.

Nama method:

calculateAverageAge(String filename)

Penjelasan:

- Membaca data dari file menggunakan BufferedReader.
- Memisahkan data menggunakan split(",").
- Mengambil data usia pada indeks ke-1.
- Mengubah usia menjadi integer.
- Menjumlahkan seluruh usia yang valid.
- Menghitung jumlah data.
- Membagi total usia dengan jumlah data.

Rumus:

Rata-rata = Total seluruh usia / Jumlah data


MODIFIKASI 3:
Menambahkan data baru tanpa menghapus data lama.

Kode yang diubah:

FileWriter(filename, true)

Penjelasan:

- Parameter true mengaktifkan mode append.
- Data baru ditambahkan di akhir file.
- Data sebelumnya tetap dipertahankan.
- Jika menggunakan false atau tanpa parameter,
  penulisan akan menimpa isi file sebelumnya.



*/
    

