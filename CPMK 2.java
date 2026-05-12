// ======================================
// CPMK 2
// Enkapsulasi & Relasi Kelas (Agregasi)
// ======================================

// Class Buku
class Buku {

    // Enkapsulasi
    // Semua atribut dibuat private
    private String isbn;
    private String judul;
    private String pengarang;
    private boolean tersedia;

    // Constructor
    Buku(String isbn, String judul,
         String pengarang, boolean tersedia) {

        this.isbn = isbn;
        this.judul = judul;
        this.pengarang = pengarang;
        this.tersedia = tersedia;
    }

    // Getter
    public String getIsbn() {
        return isbn;
    }

    public String getJudul() {
        return judul;
    }

    public String getPengarang() {
        return pengarang;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    // Setter hanya untuk tersedia
    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}

// Class Anggota
class Anggota {

    // Atribut private
    private String id;
    private String nama;
    private String email;

    // Relasi Agregasi
    // Anggota memiliki daftar buku yang dipinjam
    private Buku[] daftarPinjaman = new Buku[3];

    private int jumlahPinjam = 0;

    // Constructor
    Anggota(String id, String nama, String email) {

        this.id = id;
        this.nama = nama;
        this.email = email;
    }

    // Method pinjam buku
    void pinjamBuku(Buku buku) {

        // Cek ketersediaan buku
        if (!buku.isTersedia()) {

            System.out.println("Buku tidak tersedia.");
            return;
        }

        // Maksimal 3 buku
        if (jumlahPinjam >= 3) {

            System.out.println("Maksimal pinjam 3 buku.");
            return;
        }

        // Tambah buku ke daftar pinjaman
        daftarPinjaman[jumlahPinjam] = buku;

        jumlahPinjam++;

        // Ubah status buku
        buku.setTersedia(false);

        System.out.println(
                nama + " berhasil meminjam buku: "
                        + buku.getJudul()
        );
    }

    // Method kembalikan buku
    void kembalikanBuku(Buku buku) {

        for (int i = 0; i < jumlahPinjam; i++) {

            if (daftarPinjaman[i] == buku) {

                // Geser array
                for (int j = i; j < jumlahPinjam - 1; j++) {

                    daftarPinjaman[j] =
                            daftarPinjaman[j + 1];
                }

                daftarPinjaman[jumlahPinjam - 1] = null;

                jumlahPinjam--;

                // Buku tersedia kembali
                buku.setTersedia(true);

                System.out.println(
                        "Buku berhasil dikembalikan."
                );

                return;
            }
        }

        System.out.println("Buku tidak ditemukan.");
    }

    // Method tampilkan pinjaman
    void tampilkanPinjaman() {

        System.out.println(
                "\nDaftar Buku yang Dipinjam:"
        );

        for (int i = 0; i < jumlahPinjam; i++) {

            System.out.println(
                    "- " +
                    daftarPinjaman[i].getJudul()
            );
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        // Menampilkan Identitas di Atas Output
        System.out.println("Nama  : Rahmadi Subagio");
        System.out.println("NIM   : 552010125009");
        System.out.println("Judul : Enkapsulasi Dan Relasi Kelas(Agregasi");
        System.out.println("===================================================\n");

        // Membuat objek Buku
        Buku b1 = new Buku(
                "ISBN001",
                "Pemrograman Java",
                "Andi",
                true
        );

        Buku b2 = new Buku(
                "ISBN002",
                "Basis Data",
                "Budi",
                true
        );

        // Membuat objek Anggota (Nama sudah diganti menjadi Rahmadi)
        Anggota anggota1 = new Anggota(
                "A001",
                "Rahmadi",
                "rahmadi@gmail.com"
        );

        // Skenario peminjaman
        anggota1.pinjamBuku(b1);

        anggota1.pinjamBuku(b2);

        // Menampilkan buku dipinjam
        anggota1.tampilkanPinjaman();

        // Skenario pengembalian
        anggota1.kembalikanBuku(b1);

        // Menampilkan daftar setelah pengembalian
        anggota1.tampilkanPinjaman();
    }
}