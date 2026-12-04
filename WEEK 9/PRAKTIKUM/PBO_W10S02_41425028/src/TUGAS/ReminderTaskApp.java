/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TUGAS;

/**
 *
 * @author ADVAN
 */
import java.util.Timer;
import java.util.TimerTask;

public class ReminderTaskApp {
    public static void main(String[] args) {
        // Menampilkan pesan awal sesuai output 1
        System.out.println("Task scheduled.");

        // Membuat objek Timer untuk menjadwalkan tugas di background
        Timer timer = new Timer();
        
        // Menjadwalkan tugas untuk mencetak "time's up!" setelah 15 detik (15000 milidetik)
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println("time's up!");
                // Menghentikan timer agar program berhenti total setelah tugas selesai
                timer.cancel();
            }
        }, 15000);
    }
}

/*
   PENJELASAN PROGRAM SOAL 1:
   
   1. Import Library:
      - Menggunakan 'java.util.Timer' dan 'java.util.TimerTask' untuk menangani 
        penjadwalan waktu secara asinkron tanpa memblokir thread utama.
   
   2. 'System.out.println("Task scheduled.");':
      - Baris ini langsung dieksekusi di awal untuk menampilkan teks "Task scheduled." 
        sesuai dengan instruksi Output 1 pada soal.
   
   3. 'Timer timer = new Timer();':
      - Menginisialisasi objek Timer baru yang bertindak sebagai pengatur waktu/jadwal.
   
   4. 'timer.schedule(new TimerTask() { ... }, 15000);':
      - Method schedule digunakan untuk menjalankan task di dalam method run() 
        setelah jeda waktu 15000 milidetik (15 detik). 
      - Ini memenuhi syarat "DILARANG menggunakan metode sleep()" karena penundaan 
        waktu dikelola oleh Timer, sehingga thread utama tidak perlu dibekukan (freeze).
   
   5. 'timer.cancel();':
      - Dipanggil di akhir task untuk menghentikan thread timer agar aplikasi Java 
        bisa selesai dan keluar dengan normal (tidak berjalan terus-menerus di background).
    */