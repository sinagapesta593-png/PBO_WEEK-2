
import java.util.*;

public class StringManipulation {

    public static void main(String[] args) {

        String text = "Hello World! Welcome to Java Programming";

        // Menampilkan operasi dasar String.
        System.out.println("=== BASIC STRING OPERATIONS ===");
        System.out.println("Original: '" + text + "'");
        System.out.println("Length: " + text.length());
        System.out.println("Trimmed: '" + text.trim() + "'");
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());

        // Menampilkan operasi substring dan indexing.
        System.out.println("\n=== SUBSTRING & INDEXING ===");
        System.out.println("Character at index 5: " + text.charAt(5));
        System.out.println("Substring (7-12): " + text.substring(7, 12));
        System.out.println("Index of Java: " + text.indexOf("Java"));
        System.out.println("Last index of a: " + text.lastIndexOf("a"));

        // Menampilkan operasi replacement dan comparison.
        System.out.println("\n=== REPLACEMENT & COMPARISON ===");
        System.out.println("Replace Java with Python: "
                + text.replace("Java", "Python"));
        System.out.println("Contains Programming: "
                + text.contains("Programming"));
        System.out.println("Starts with Hello: "
                + text.startsWith("Hello"));
        System.out.println("Ends with Programming: "
                + text.trim().endsWith("Programming"));

        // Memisahkan teks menjadi beberapa kata.
        System.out.println("\n=== SPLIT & JOIN ===");
        String[] words = text.trim().split("\\s+");

        System.out.println("Number of words: " + words.length);
        System.out.println("Words: " + String.join(", ", words));

        // MODIFIKASI 1:
        // Menampilkan kata yang panjangnya lebih dari 4.
       
        System.out.println("\n=== WORDS LONGER THAN 4 CHARACTERS ===");

        // Melakukan perulangan untuk setiap kata.
        for (String word : words) {

            // Memeriksa apakah panjang kata lebih dari 4.
            if (word.length() > 4) {

                // Menampilkan kata yang memenuhi kondisi.
                System.out.println(word);
            }
        }

        // MODIFIKASI 2:
        // Menghitung jumlah huruf vokal dalam String.

        System.out.println("\n=== VOWEL COUNT ===");

        // Memanggil method hitungVokal().
        System.out.println("Jumlah huruf vokal: " + hitungVokal(text));

        // Menampilkan penggunaan StringBuilder.
        System.out.println("\n=== STRING BUILDER ===");

        StringBuilder sb = new StringBuilder();

        sb.append("Java");
        sb.append(" Programming");
        sb.insert(0, "Learn ");
        sb.reverse();

        System.out.println("Reversed: " + sb.toString());
    }

    // METHOD TAMBAHAN (MODIFIKASI 2)
    // Method untuk menghitung jumlah huruf vokal.
    
    public static int hitungVokal(String kalimat) {

        // Menyimpan huruf vokal.
        String vokal = "aiueoAIUEO";

        // Menyimpan jumlah huruf vokal.
        int jumlah = 0;

        // Memeriksa setiap karakter dalam kalimat.
        for (int i = 0; i < kalimat.length(); i++) {

            // Mengambil karakter berdasarkan indeks.
            char karakter = kalimat.charAt(i);

            // Memeriksa apakah karakter termasuk huruf vokal.
            if (vokal.indexOf(karakter) != -1) {

                // Menambahkan jumlah jika ditemukan vokal.
                jumlah++;
            }
        }

        // Mengembalikan hasil perhitungan.
        return jumlah;
    }
}

/*

*JAWABAN PERTANYAAN PRAKTIKUM BAGIAN 1

1. Mengapa startsWith("Hello") mengembalikan false?

Jawaban:
Karena String text memiliki dua spasi di bagian awal.
Method startsWith() memeriksa karakter mulai dari posisi
pertama. Karena karakter pertama adalah spasi, bukan
huruf H, maka hasilnya false.

Solusi:
Menggunakan text.trim().startsWith("Hello").
Method trim() menghapus spasi di awal dan akhir String.


2. Apa perbedaan antara String dan StringBuilder?

Jawaban:
String bersifat immutable, artinya nilai String tidak
dapat diubah secara langsung setelah objek dibuat.
Jika dilakukan perubahan, Java akan menghasilkan objek
String baru.

Sedangkan StringBuilder bersifat mutable, artinya isi
teks dapat diubah tanpa harus membuat objek baru.

String cocok untuk menyimpan teks biasa, sedangkan
StringBuilder cocok untuk manipulasi teks berulang.


3. Bagaimana cara mengambil hanya kata "Java" dari
   String tersebut?

Jawaban:
Menggunakan kombinasi method indexOf() dan substring().

Contoh:

int posisi = text.indexOf("Java");
String hasil = text.substring(posisi, posisi + 4);

System.out.println(hasil);

Hasil:
Java


*PENJELASAN HASIL MODIFIKASI 


MODIFIKASI 1:
Menampilkan kata yang panjangnya lebih dari 4 karakter.

Kode yang ditambahkan:

for (String word : words) {
    if (word.length() > 4) {
        System.out.println(word);
    }
}

Penjelasan:
- for digunakan untuk memeriksa setiap kata.
- word.length() menghitung panjang kata.
- > 4 memeriksa apakah panjang kata lebih dari 4.
- println() menampilkan kata yang memenuhi kondisi.


MODIFIKASI 2:
Membuat method untuk menghitung jumlah huruf vokal.

Method yang ditambahkan:

public static int hitungVokal(String kalimat)

Penjelasan:
- String kalimat merupakan teks yang akan diperiksa.
- String vokal menyimpan huruf a, i, u, e, o.
- for digunakan untuk memeriksa karakter satu per satu.
- indexOf() memeriksa apakah karakter termasuk vokal.
- jumlah++ menambahkan penghitung setiap menemukan vokal.
- return jumlah mengembalikan hasil perhitungan.

*/
