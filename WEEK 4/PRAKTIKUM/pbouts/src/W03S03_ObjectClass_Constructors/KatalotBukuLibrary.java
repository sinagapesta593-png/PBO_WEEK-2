package W03S03_ObjectClass_Constructors;

/**
 * Modul 5 - Kasus 1: Katalog Perpustakaan
 * Implementasi Override method toString(), equals(), dan hashCode() dari Class Object.
 */
public class KatalotBukuLibrary {

    static class Buku {
        private String isbn;
        private String judul;

        public Buku(String isbn, String judul) {
            this.isbn = isbn;
            this.judul = judul;
        }

        @Override
        public String toString() {
            return "Buku [ISBN=" + isbn + ", Judul=" + judul + "]";
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Buku buku = (Buku) obj;
            return isbn.equals(buku.isbn);
        }

        @Override
        public int hashCode() {
            return isbn.hashCode();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== KASUS 1: KATALOG PERPUSTAKAAN ===");
        Buku b1 = new Buku("978-1234", "Struktur Data");
        Buku b2 = new Buku("978-1234", "Struktur Data");

        System.out.println(b1.toString());
        System.out.println("Apakah b1 sama dengan b2 (equals)? " + b1.equals(b2));
        System.out.println("HashCode b1: " + b1.hashCode());
        System.out.println("HashCode b2: " + b2.hashCode());
    }
}
