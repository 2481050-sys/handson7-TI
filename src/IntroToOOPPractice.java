import java.util.*;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        String namaMhs1 = "Juan";
        String nimMhs1 = "2481013";
        String jurusanMhs1 = "Informatika";
        double ipkMhs1 = 3.7;

        String namaMhs2 = "Niko";
        String nimMhs2 = "2481023";
        String jurusanMhs2 = "Sistem Informasi";
        double ipkMhs2 = 3.2;

        String namaMhs3 = "Lisal";
        String nimMhs3 = "2481021";
        String jurusanMhs3 = "Teknik Komputer";
        double ipkMhs3 = 2.8;

        // Print semua data mahasiswa (cara prosedural)
        System.out.println("Mahasiswa 1: " + namaMhs1 + " (" + nimMhs1 + "), " + jurusanMhs1 + ", IPK: " + ipkMhs1);
        System.out.println("Mahasiswa 2: " + namaMhs2 + " (" + nimMhs2 + "), " + jurusanMhs2 + ", IPK: " + ipkMhs2);
        System.out.println("Mahasiswa 3: " + namaMhs3 + " (" + nimMhs3 + "), " + jurusanMhs3 + ", IPK: " + ipkMhs3);

        System.out.println("\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        // 1. Banyak variabel, sulit dikelola jika data banyak
        // 2. Tidak bisa mengelompokkan perilaku/data menjadi satu kesatuan
        // 3. Sulit dikembangkan, misal menambah fitur lulus/predikat

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Buat object mahasiswa dan isi datanya (pakai data yang kamu minta)
        Mahasiswa m1 = new Mahasiswa("Juan", "2481013", "Informatika", 3.7);
        Mahasiswa m2 = new Mahasiswa("Niko", "2481023", "Sistem Informasi", 3.2);
        Mahasiswa m3 = new Mahasiswa("Lisal", "2481021", "Teknik Komputer", 2.8);

        m1.tampilkanInfo();
        m2.tampilkanInfo();
        m3.tampilkanInfo();

        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\n=== ANALOGI DUNIA NYATA: PERPUSTAKAAN ===");

        Buku b1 = new Buku("Pemrograman Java", "John Doe", "12345", 2020, true);
        Buku b2 = new Buku("Basis Data", "Jane Smith", "67890", 2021, true);

        Perpustakaan perpus = new Perpustakaan();
        perpus.tambahBuku(b1);
        perpus.tambahBuku(b2);

        perpus.pinjamBuku("Pemrograman Java", m1);
        perpus.pinjamBuku("Basis Data", m2);

        perpus.kembalikanBuku("Pemrograman Java", m1);

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\n=== KEUNTUNGAN OOP ===");
        // 1. Data dan perilaku bisa disatukan dalam satu class
        // 2. Reusable (bisa digunakan ulang untuk banyak objek)
        // 3. Lebih mudah dirawat dan dikembangkan
        // 4. Dapat dibuat modular (mudah dipahami bagian-bagiannya)
        // 5. Dapat menggunakan konsep inheritance, polymorphism, encapsulation
    }
}

// ===== DEFINISI CLASS =====
class Mahasiswa {
    String nama;
    String nim;
    String jurusan;
    double ipk;

    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        this.ipk = ipk;
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama + ", NIM: " + nim + ", Jurusan: " + jurusan +
                ", IPK: " + ipk + ", Lulus: " + (isLulus() ? "Ya" : "Tidak") +
                ", Predikat: " + getPredikat());
    }

    public boolean isLulus() {
        return ipk >= 2.75;
    }

    public String getPredikat() {
        if (ipk >= 3.75) return "Cumlaude";
        else if (ipk >= 3.0) return "Baik";
        else if (ipk >= 2.75) return "Cukup";
        else return "Kurang";
    }
}

class Buku {
    String judul;
    String penulis;
    String isbn;
    int tahunTerbit;
    boolean tersedia;

    public Buku(String judul, String penulis, String isbn, int tahunTerbit, boolean tersedia) {
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.tahunTerbit = tahunTerbit;
        this.tersedia = tersedia;
    }

    public void tampilkanInfo() {
        System.out.println("Judul: " + judul + ", Penulis: " + penulis + ", Tahun: " + tahunTerbit +
                ", Tersedia: " + (tersedia ? "Ya" : "Tidak"));
    }

    public void pinjam() {
        if (tersedia) {
            tersedia = false;
            System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sedang tidak tersedia.");
        }
    }

    public void kembalikan() {
        tersedia = true;
        System.out.println("Buku \"" + judul + "\" telah dikembalikan.");
    }
}

class Perpustakaan {
    ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku b) {
        daftarBuku.add(b);
        System.out.println("Buku \"" + b.judul + "\" ditambahkan ke perpustakaan.");
    }

    public void pinjamBuku(String judul, Mahasiswa mhs) {
        for (Buku b : daftarBuku) {
            if (b.judul.equalsIgnoreCase(judul)) {
                System.out.println(mhs.nama + " mencoba meminjam buku: " + judul);
                b.pinjam();
                return;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan.");
    }

    public void kembalikanBuku(String judul, Mahasiswa mhs) {
        for (Buku b : daftarBuku) {
            if (b.judul.equalsIgnoreCase(judul)) {
                System.out.println(mhs.nama + " mengembalikan buku: " + judul);
                b.kembalikan();
                return;
            }
        }
        System.out.println("Buku dengan judul \"" + judul + "\" tidak ditemukan di sistem.");
    }
}