**1. Tulis kebutuhan**



* Apa yang harus dilakukan kode: Mengelola persewaan mainan/aksesoris anak (Item unik yang memiliki banyak unit Barang ber-ID urut), kategori hirarkis beserta levelnya, level keanggotaan (Bronze, Silver, Gold) berbasis poin yang batasnya dinamis, tarif sewa dan royalti per level, pemesanan multi-barang dengan tanggal sewa \& tanggal kembali berbeda per item, pengiriman dan pengembalian bertahap dengan nomor resi unik, multi-alamat unik per nama, fitur chat anggota-admin, serta review barang.
* Aturan dan kasus batas: Nama Item tidak boleh duplikat; usia terkecil tidak boleh melebihi usia terbesar; alamat anggota unik berdasarkan nama alamat; review hanya dapat ditulis oleh anggota yang sedang atau pernah menyewa barang terkait; setiap pengiriman/pengembalian hanya terikat pada satu pemesanan.



**2. Baca draf**



**Cocokkan setiap aturan dengan baris kode:**



* Keunikan nama item \& batas usia: Dicek di konstruktor Item.java menggunakan Set<String> NAMA\_ITEM\_TERDAFTAR dan validasi usiaTerkecil > usiaTerbesar.
* ID otomatis barang, pesanan, \& resi: Diimplementasikan di IdGenerator.java menggunakan AtomicInteger (BRG-0001, ORD-00100, KRM-001000, KMB-001001).
* Kategori berjenjang \& level: Diimplementasikan di Kategori.java lewat relasi parentKategori dan metode tambahSubKategori() yang otomatis menambah levelKategori + 1.
* Level keanggotaan \& poin dinamis: Diimplementasikan di MembershipLevel.java (setMinimumPoin) dan Anggota.java (evaluasiLevel).
* Tarif \& royalti per level: Disimpan pada Barang.java menggunakan Map<String, TarifLevel> tarifPerLevel.
* Pemesanan, logistik bertahap, \& perhitungan biaya: Diimplementasikan di Pemesanan.java (hitungNominalHargaSewa, hitungNominalOngkos) serta DetailPemesanan.java (tanggalKembali = tanggalSewa.plusDays(durasiHari)).
* Otorisasi review: Dicek pada Barang.tambahReview() melalui penyewaTerverifikasiIds.contains(anggota.getId()).

