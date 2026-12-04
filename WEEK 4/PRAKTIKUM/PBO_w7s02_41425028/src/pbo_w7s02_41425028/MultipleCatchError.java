/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo_w7s02_41425028;

/**
 *
 * @author ADVAN
 */
public class MultipleCatchError {
    public static void main(String[] args) {
        try {
            int a = 2 / 0;
            int c[] = new int[1];
            c[10] = 5;
        } catch (Exception e) {
            System.out.println("Exception caught");
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught");
        }
    }
}
//soal 5 b dan c

// b. Coba eksekusi program dengan sebuah argument. Catch statement mana yang dieksekusi?
// jawaban: Yang dieksekusi adalah blok catch (Exception e).
// Alasan: Karena saat ada argumen (n > 0), program masuk ke blok else dan menjalankan c[21] = 5. 
//         Ini memicu error ArrayIndexOutOfBoundsException. Karena tidak ada blok catch khusus untuk ArrayIndexOutOfBoundsException, 
//         error tersebut ditangkap oleh blok catch (Exception e) karena kelas Exception adalah induk (superclass) dari semua jenis exception.


// c. Apa yang terjadi jika posisi catch (Exception e) ditaruh di atas catch (ArithmeticException e)?
// Jawaban: Akan terjadi Error saat Kompilasi (Compile Error dengan pesan exception ArithmeticException has already been caught).
// Alasan: Karena Exception adalah induk dari semua exception, jika ia ditaruh di atas, ia akan langsung menyambar dan menangkap segala jenis error terlebih dahulu. 
//         Akibatnya, ArithmeticException di bawahnya menjadi tidak pernah tersentuh (unreachable code), dan Java melarang penulisan struktur seperti itu.