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
import java.util.Date;

public class ScheduledTimeApp {
    public static void main(String[] args) {
        System.out.println("Program started");
        
        Timer timer = new Timer();

        TimerTask task = new TimerTask() {
            private int iterasi = 0;

            @Override
            public void run() {
                // Mengambil waktu saat task mulai berjalan
                Date startTime = new Date();
                System.out.println("Time started at:" + startTime);
                
                try {
                    // Simulasi proses berjalan selama 5 detik
                    Thread.sleep(5000); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Mengambil waktu saat task selesai
                Date finishTime = new Date();
                System.out.println("Time finished at:" + finishTime);
                
                iterasi++;
                
                // Menghentikan program setelah 3 kali siklus agar memunculkan "Program cancelled"
                if (iterasi >= 3) {
                    timer.cancel();
                    System.out.println("Program cancelled");
                }
            }
        };

        // Menjalankan task secara periodik: mulai tanpa delay (0), interval setiap 5 detik (5000ms)
        timer.scheduleAtFixedRate(task, 0, 5000);
    }
}

/* 
   PENJELASAN PROGRAM SOAL 2:
  
   1. Import Library:
      - 'java.util.Timer' & 'java.util.TimerTask': Untuk penjadwalan tugas berulang.
      - 'java.util.Date': Untuk mengambil data tanggal dan waktu sistem secara riil.
   
   2. 'Timer timer = new Timer();':
      - Membuat objek timer baru untuk mengatur eksekusi periodik.
   
   3. Objek 'TimerTask task':
      - Di dalam method 'run()', kita merekam waktu awal menggunakan 'new Date()' 
        lalu mencetaknya dengan format "Time started at: [waktu]".
      - Menggunakan 'Thread.sleep(5000)' untuk memberi jeda/durasi kerja selama 5 detik.
      - Setelah 5 detik berlalu, waktu selesai direkam kembali menggunakan 'new Date()' 
        dan dicetak dengan format "Time finished at: [waktu]".
   
   4. 'timer.scheduleAtFixedRate(task, 0, 5000);':
      - Method ini menjalankan task secara terus-menerus dengan jadwal tetap.
      - Angka '0' berarti tugas langsung dimulai tanpa penundaan awal.
      - Angka '5000' berarti siklus diulang secara konsisten setiap 5.000 milidetik (5 detik), 
      sesuai dengan ketentuan soal.
   
   5. Logika Berhenti ('timer.cancel()'):
      - Variabel 'iterasi' menghitung berapa kali perulangan berjalan. Ketika mencapai 3 kali, 
        timer dibatalkan dan teks "Program cancelled" dicetak untuk mengakhiri program.
  */
