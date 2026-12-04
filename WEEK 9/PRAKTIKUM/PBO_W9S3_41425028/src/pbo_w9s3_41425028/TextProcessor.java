/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w9s3_41425028;

/**
 *
 * @author ADVAN
 */
import java.io.*;
import java.util.*; 

public class TextProcessor {
    // Method main sebagai titik awal program.
    public static void main(String[] args) {

        // Menentukan nama file sumber.
        String sourceFile = "source.txt";

        // Menentukan nama file hasil pemrosesan.
        String processedFile = "processed.txt";

        // Menentukan nama file laporan.
        String reportFile = "report.txt";

        // Membuat file teks contoh.
        createSampleFile(sourceFile);

        // Memproses file dan menghitung statistik.
        processTextFile(sourceFile, processedFile, reportFile);

        // Menampilkan isi laporan ke terminal.
        displayReport(reportFile);

        // MODIFIKASI 3:
        // Membuat file CSV contoh.
        createSampleCSV("data.csv");

        // MODIFIKASI 3:
        // Memproses CSV dan menghasilkan summary statistics.
        processCSV("data.csv", "csv_report.txt");
    }

    // Method untuk membuat file teks contoh.
    public static void createSampleFile(String filename) {

        // Menyimpan beberapa kalimat contoh ke dalam array.
        String[] sampleText = {
            "Java programming is fun and powerful.",
            "Streams and Files are important concepts.",
            "Exception handling makes code robust.",
            "String manipulation is frequently used.",
            "Practice makes perfect in programming."
        };

        // Membuka file untuk menulis data.
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filename))) {

            // Melakukan perulangan untuk setiap kalimat.
            for (String line : sampleText) {

                // Menulis kalimat ke dalam file.
                writer.write(line);

                // Membuat baris baru.
                writer.newLine();
            }

            // Menampilkan pesan jika file berhasil dibuat.
            System.out.println("Sample file created: " + filename);

        } catch (IOException e) {

            // Menangani kesalahan ketika membuat file.
            System.out.println("Error creating sample file: "
                    + e.getMessage());
        }
    }

    // Method untuk membaca dan memproses file teks.
    public static void processTextFile(
            String inputFile, String outputFile, String reportFile) {

        // Membuka file input, output, dan laporan.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(
                new FileWriter(outputFile));
             BufferedWriter reportWriter = new BufferedWriter(
                new FileWriter(reportFile))) {

            // Variabel untuk menyimpan setiap baris teks.
            String line;

            // Menghitung jumlah baris.
            int totalLines = 0;

            // Menghitung jumlah kata.
            int totalWords = 0;

            // Menghitung jumlah karakter.
            int totalChars = 0;

            // Menyimpan frekuensi setiap karakter.
            Map<Character, Integer> charFrequency = new HashMap<>();

            // MODIFIKASI 1:
            // Variabel untuk menghitung jumlah kalimat.
            int totalSentences = 0;

            // MODIFIKASI 2:
            // Menyimpan frekuensi setiap kata.
            Map<String, Integer> wordFrequency = new HashMap<>();

            // Membaca file selama masih terdapat baris.
            while ((line = reader.readLine()) != null) {

                // Menambah jumlah baris.
                totalLines++;

                // Mengubah seluruh teks menjadi huruf kapital.
                String processedLine = line.toUpperCase();

                // Menulis teks hasil proses ke file output.
                writer.write(processedLine);
                writer.newLine();

                // Memisahkan teks berdasarkan spasi.
                String[] words = line.split("\\s+");

                // Menambah jumlah kata.
                totalWords += words.length;

                // Menambah jumlah karakter.
                totalChars += line.length();

                // Menghitung frekuensi setiap karakter.
                for (char c : line.toLowerCase().toCharArray()) {

                    // Memeriksa apakah karakter adalah huruf.
                    if (Character.isLetter(c)) {

                        // Menambah frekuensi karakter.
                        charFrequency.put(
                                c, charFrequency.getOrDefault(c, 0) + 1);
                    }
                }

                // MODIFIKASI 1: MENGHITUNG JUMLAH KALIMAT
               
                // Memeriksa setiap karakter dalam baris.
                for (int i = 0; i < line.length(); i++) {

                    // Jika ditemukan tanda titik, jumlah kalimat bertambah.
                    if (line.charAt(i) == '.') {
                        totalSentences++;
                    }
                }

                // =========================================
                // MODIFIKASI 2: MENGHITUNG FREKUENSI KATA
                // =========================================

                // Mengubah teks menjadi huruf kecil.
                String lowerLine = line.toLowerCase();

                // Memisahkan teks menjadi beberapa kata.
                String[] wordArray = lowerLine.split("\\s+");

                // Memeriksa setiap kata.
                for (String word : wordArray) {

                    // Menghapus tanda baca pada kata.
                    word = word.replaceAll(
                            "[^\\p{L}\\p{N}']", "");

                    // Memastikan kata tidak kosong.
                    if (!word.isEmpty()) {

                        // Menambah frekuensi kata.
                        wordFrequency.put(
                                word, wordFrequency.getOrDefault(word, 0) + 1);
                    }
                }
            }
            
            // MENULIS HASIL STATISTIK KE FILE REPORT
          
            // Menulis judul laporan.
            reportWriter.write("=== TEXT PROCESSING REPORT ===");
            reportWriter.newLine();

            // Menulis jumlah baris.
            reportWriter.write("Total Lines: " + totalLines);
            reportWriter.newLine();

            // Menulis jumlah kata.
            reportWriter.write("Total Words: " + totalWords);
            reportWriter.newLine();

            // Menulis jumlah karakter.
            reportWriter.write("Total Characters: " + totalChars);
            reportWriter.newLine();

            // Menghitung dan menulis rata-rata kata per baris.
            if (totalLines > 0) {
                reportWriter.write("Average Words per Line: "
                        + ((double) totalWords / totalLines));
            } else {
                reportWriter.write("Average Words per Line: 0");
            }
            reportWriter.newLine();

            // =========================================
            // MODIFIKASI 1: MENULIS JUMLAH KALIMAT
            // =========================================

            // Menulis jumlah kalimat ke laporan.
            reportWriter.write("Total Sentences: " + totalSentences);
            reportWriter.newLine();

            // =========================================
            // MENULIS FREKUENSI KARAKTER
            // =========================================

            // Menulis judul frekuensi karakter.
            reportWriter.newLine();
            reportWriter.write("CHARACTER FREQUENCY:");
            reportWriter.newLine();

            // Mengubah data HashMap menjadi List.
            List<Map.Entry<Character, Integer>> sortedChars =
                    new ArrayList<>(charFrequency.entrySet());

            // Mengurutkan karakter berdasarkan frekuensi tertinggi.
            sortedChars.sort((a, b) ->
                    b.getValue().compareTo(a.getValue()));

            // Menampilkan setiap karakter dan frekuensinya.
            for (Map.Entry<Character, Integer> entry : sortedChars) {

                // Menulis karakter dan jumlah kemunculannya.
                reportWriter.write(
                        entry.getKey() + ": " + entry.getValue());
                reportWriter.newLine();
            }

            // MODIFIKASI 2: KATA PALING SERING MUNCUL
         
            // Menentukan variabel untuk menyimpan kata terbanyak.
            String mostFrequentWord = "";

            // Menyimpan frekuensi tertinggi.
            int highestFrequency = 0;

            // Memeriksa seluruh data frekuensi kata.
            for (Map.Entry<String, Integer> entry
                    : wordFrequency.entrySet()) {

                // Memeriksa apakah frekuensi lebih tinggi.
                if (entry.getValue() > highestFrequency) {

                    // Menyimpan kata dengan frekuensi tertinggi.
                    highestFrequency = entry.getValue();

                    // Menyimpan nama kata.
                    mostFrequentWord = entry.getKey();
                }
            }

            // Menulis hasil kata paling sering muncul.
            reportWriter.newLine();
            reportWriter.write("MOST FREQUENT WORD:");
            reportWriter.newLine();

            // Menampilkan kata dan jumlah kemunculannya.
            if (highestFrequency > 0) {
                reportWriter.write(
                        mostFrequentWord + ": " + highestFrequency);
            } else {
                reportWriter.write("Tidak ada kata yang ditemukan.");
            }

            reportWriter.newLine();

            // Menampilkan pesan bahwa proses selesai.
            System.out.println("File processing completed!");

            // Menampilkan nama file input.
            System.out.println("- Input: " + inputFile);

            // Menampilkan nama file output.
            System.out.println("- Output: " + outputFile);

            // Menampilkan nama file laporan.
            System.out.println("- Report: " + reportFile);

        } catch (IOException e) {

            // Menangani kesalahan ketika memproses file.
            System.out.println("Error processing files: "
                    + e.getMessage());
        }
    }

    // Method untuk menampilkan isi laporan.
    public static void displayReport(String reportFile) {

        // Menampilkan judul laporan.
        System.out.println("\n=== PROCESSING REPORT ===");

        // Membuka file laporan untuk dibaca.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(reportFile))) {

            // Variabel untuk menyimpan setiap baris.
            String line;

            // Membaca dan menampilkan seluruh isi laporan.
            while ((line = reader.readLine()) != null) {

                // Menampilkan isi baris laporan.
                System.out.println(line);
            }

        } catch (IOException e) {

            // Menangani kesalahan ketika membaca laporan.
            System.out.println("Error reading report: "
                    + e.getMessage());
        }
    }
    
    // MODIFIKASI 3: MEMBUAT FILE CSV CONTOH

    // Method untuk membuat data CSV contoh.
    public static void createSampleCSV(String filename) {

        // Membuka file CSV untuk ditulis.
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filename))) {

            // Menulis judul kolom CSV.
            writer.write("Name,Age,Score");
            writer.newLine();

            // Menulis data mahasiswa pertama.
            writer.write("Alice,20,85");
            writer.newLine();

            // Menulis data mahasiswa kedua.
            writer.write("Bob,22,90");
            writer.newLine();

            // Menulis data mahasiswa ketiga.
            writer.write("Charlie,21,80");
            writer.newLine();

            // Menulis data mahasiswa keempat.
            writer.write("Diana,23,95");
            writer.newLine();

            // Menampilkan pesan jika CSV berhasil dibuat.
            System.out.println("\nCSV file created: " + filename);

        } catch (IOException e) {

            // Menangani kesalahan ketika membuat CSV.
            System.out.println("Error creating CSV: "
                    + e.getMessage());
        }
    }

    // MODIFIKASI 3: MEMPROSES CSV DAN SUMMARY STATISTICS

    // Method untuk membaca CSV dan menghasilkan statistik.
    public static void processCSV(String inputFile, String reportFile) {

        // Menyimpan jumlah data mahasiswa.
        int totalStudents = 0;

        // Menyimpan total usia.
        int totalAge = 0;

        // Menyimpan total nilai.
        int totalScore = 0;

        // Menyimpan usia terendah.
        int minAge = Integer.MAX_VALUE;

        // Menyimpan usia tertinggi.
        int maxAge = Integer.MIN_VALUE;

        // Menyimpan nilai terendah.
        int minScore = Integer.MAX_VALUE;

        // Menyimpan nilai tertinggi.
        int maxScore = Integer.MIN_VALUE;

        // Membuka file CSV untuk dibaca.
        try (BufferedReader reader = new BufferedReader(
                new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(
                new FileWriter(reportFile))) {

            // Membaca baris pertama yang berisi header CSV.
            String header = reader.readLine();

            // Memeriksa apakah file CSV kosong.
            if (header == null) {
                System.out.println("File CSV kosong.");
                return;
            }

            // Menyimpan baris data CSV.
            String line;

            // Membaca setiap baris data CSV.
            while ((line = reader.readLine()) != null) {

                // Memisahkan kolom berdasarkan tanda koma.
                String[] data = line.split(",");

                // Memeriksa jumlah kolom.
                if (data.length != 3) {
                    System.out.println("Format CSV tidak valid: " + line);
                    continue;
                }

                // Menangani kesalahan konversi angka.
                try {

                    // Mengambil nama mahasiswa.
                    String name = data[0].trim();

                    // Mengubah usia menjadi integer.
                    int age = Integer.parseInt(data[1].trim());

                    // Mengubah nilai menjadi integer.
                    int score = Integer.parseInt(data[2].trim());

                    // Menambah jumlah mahasiswa.
                    totalStudents++;

                    // Menambahkan usia ke total.
                    totalAge += age;

                    // Menambahkan nilai ke total.
                    totalScore += score;

                    // Memeriksa usia terendah.
                    if (age < minAge) {
                        minAge = age;
                    }

                    // Memeriksa usia tertinggi.
                    if (age > maxAge) {
                        maxAge = age;
                    }

                    // Memeriksa nilai terendah.
                    if (score < minScore) {
                        minScore = score;
                    }

                    // Memeriksa nilai tertinggi.
                    if (score > maxScore) {
                        maxScore = score;
                    }

                    // Menampilkan data yang berhasil diproses.
                    System.out.println("CSV Processed: "
                            + name + ", Age: " + age
                            + ", Score: " + score);

                } catch (NumberFormatException e) {

                    // Menangani usia atau nilai yang bukan angka.
                    System.out.println(
                            "Data angka tidak valid: " + line);
                }
            }

            // Menulis judul laporan CSV.
            writer.write("=== CSV SUMMARY STATISTICS ===");
            writer.newLine();

            // Menulis nama file yang diproses.
            writer.write("Input File: " + inputFile);
            writer.newLine();

            // Memeriksa apakah ada data mahasiswa yang valid.
            if (totalStudents > 0) {

                // Menulis jumlah mahasiswa.
                writer.write("Total Students: " + totalStudents);
                writer.newLine();

                // Menulis rata-rata usia.
                writer.write("Average Age: "
                        + ((double) totalAge / totalStudents));
                writer.newLine();

                // Menulis usia terendah.
                writer.write("Minimum Age: " + minAge);
                writer.newLine();

                // Menulis usia tertinggi.
                writer.write("Maximum Age: " + maxAge);
                writer.newLine();

                // Menulis rata-rata nilai.
                writer.write("Average Score: "
                        + ((double) totalScore / totalStudents));
                writer.newLine();

                // Menulis nilai terendah.
                writer.write("Minimum Score: " + minScore);
                writer.newLine();

                // Menulis nilai tertinggi.
                writer.write("Maximum Score: " + maxScore);
                writer.newLine();

            } else {

                // Menampilkan pesan jika tidak ada data valid.
                writer.write("Tidak ada data CSV yang valid.");
                writer.newLine();
            }

            // Menampilkan pesan bahwa laporan CSV berhasil dibuat.
            System.out.println(
                    "CSV summary berhasil dibuat: " + reportFile);

        } catch (IOException e) {

            // Menangani kesalahan membaca atau menulis CSV.
            System.out.println("Error processing CSV: "
                    + e.getMessage());
        }
    }
}

/*

* JAWABAN PERTANYAAN PRAKTIKUM BAGIAN 3

1. Bagaimana cara kerja HashMap untuk menghitung
   frekuensi karakter?

Jawaban:

HashMap digunakan untuk menyimpan data dalam bentuk
pasangan key dan value.

Pada program ini:
- Key digunakan untuk menyimpan karakter.
- Value digunakan untuk menyimpan jumlah kemunculan
  karakter tersebut.

Method getOrDefault() digunakan untuk mengambil nilai
frekuensi yang sudah ada. Jika karakter belum ditemukan,
nilai awalnya adalah 0.

Kemudian nilai tersebut ditambah 1 setiap kali karakter
yang sama ditemukan.

Contoh:
a = 5
b = 3
c = 2

Artinya:
Huruf a muncul sebanyak 5 kali.
Huruf b muncul sebanyak 3 kali.
Huruf c muncul sebanyak 2 kali.


2. Mengapa kita menggunakan \\s+ untuk split words
   daripada spasi biasa?

Jawaban:

\\s+ merupakan regular expression yang digunakan untuk
memisahkan teks berdasarkan satu atau lebih karakter
whitespace.

Whitespace dapat berupa:
- Spasi.
- Tab.
- Baris baru.

Jika menggunakan spasi biasa, pemisahan hanya berdasarkan
karakter spasi dan dapat menghasilkan bagian kosong ketika
terdapat beberapa spasi berurutan.

Dengan menggunakan \\s+, pemisahan kata menjadi lebih
fleksibel dan hasilnya lebih rapi.


3. Apa keuntungan menggunakan BufferedReader/
   BufferedWriter?

Jawaban:

BufferedReader digunakan untuk membaca data teks secara
lebih efisien dengan bantuan buffer.

BufferedWriter digunakan untuk menulis data teks secara
lebih efisien dengan bantuan buffer.

Keuntungannya:
- Mengurangi operasi baca dan tulis secara langsung.
- Membantu meningkatkan efisiensi pengolahan file.
- Memiliki method readLine() untuk membaca per baris.
- Memiliki method newLine() untuk membuat baris baru.
- Memudahkan pengolahan file teks dalam jumlah banyak.

* PENJELASAN TUGAS MODIFIKASI

MODIFIKASI 1 - MUDAH:
Menghitung jumlah kalimat berdasarkan tanda titik.

Kode yang ditambahkan:

int totalSentences = 0;

for (int i = 0; i < line.length(); i++) {
    if (line.charAt(i) == '.') {
        totalSentences++;
    }
}

Penjelasan:
- totalSentences digunakan untuk menyimpan jumlah kalimat.
- for memeriksa setiap karakter pada baris.
- charAt(i) mengambil karakter berdasarkan indeks.
- Jika ditemukan tanda titik, jumlah kalimat bertambah.
- Hasilnya ditulis ke dalam report.txt.


MODIFIKASI 2 - SEDANG:
Menemukan kata yang paling sering muncul.

Kode yang ditambahkan:

Map<String, Integer> wordFrequency = new HashMap<>();

Penjelasan:
- HashMap menyimpan kata dan jumlah kemunculannya.
- Setiap kata diproses menjadi huruf kecil.
- Tanda baca dihapus agar kata yang sama tidak
  dihitung sebagai kata berbeda.
- getOrDefault() mengambil jumlah kemunculan sebelumnya.
- Frekuensi kata ditambah setiap kali kata ditemukan.
- Program mencari kata dengan frekuensi tertinggi.
- Hasilnya ditulis ke report.txt.


MODIFIKASI 3 - SULIT:
Memproses file CSV dan menghasilkan summary statistics.

Method yang ditambahkan:

createSampleCSV()
processCSV()

Penjelasan:
- createSampleCSV() membuat file CSV contoh.
- processCSV() membaca data dari file CSV.
- split(",") memisahkan data berdasarkan tanda koma.
- Integer.parseInt() mengubah data angka menjadi integer.
- Program menghitung jumlah mahasiswa.
- Program menghitung rata-rata usia.
- Program mencari usia minimum dan maksimum.
- Program menghitung rata-rata nilai.
- Program mencari nilai minimum dan maksimum.
- Hasil perhitungan disimpan ke csv_report.txt.



