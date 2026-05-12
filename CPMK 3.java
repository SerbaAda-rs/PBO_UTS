// ======================================
// CPMK 3
// Inheritance & Keyword Super
// ======================================

// Superclass
class Pengguna {

    // Atribut
    protected String id;
    protected String nama;
    protected String email;

    // Constructor
    Pengguna(String id, String nama, String email) {
        this.id = id;
        this.nama = nama;
        this.email = email;
    }

    // Method login
    void login() {
        System.out.println(id + " - " + nama + " berhasil login.");
    }

    // Method tampilkan profil
    void tampilkanProfil() {
        System.out.println("ID    : " + id);
        System.out.println("Nama  : " + nama);
        System.out.println("Email : " + email);
    }
}

// ======================================
// Subclass Instruktur
// extends Pengguna
// ======================================

class Instruktur extends Pengguna {

    // Atribut tambahan
    private String bidangKeahlian;
    private double ratingRataRata;

    // Constructor menggunakan super
    Instruktur(String id, String nama, String email,
               String bidangKeahlian,
               double ratingRataRata) {

        // super digunakan untuk memanggil constructor parent class
        super(id, nama, email);

        this.bidangKeahlian = bidangKeahlian;
        this.ratingRataRata = ratingRataRata;
    }

    // Override method tampilkanProfil
    @Override
    void tampilkanProfil() {
        // super digunakan untuk memanggil method dari parent class
        super.tampilkanProfil();

        System.out.println("Bidang Keahlian : " + bidangKeahlian);
        System.out.println("Rating          : " + ratingRataRata);
    }

    // Method tambahan
    void buatKursus(String namaKursus) {
        System.out.println(nama + " membuat kursus: " + namaKursus);
    }
}

// ======================================
// Subclass Siswa
// extends Pengguna
// ======================================

class Siswa extends Pengguna {

    // Atribut tambahan
    private String levelKelas;
    private int totalKredit;

    // Constructor menggunakan super
    Siswa(String id, String nama, String email,
          String levelKelas,
          int totalKredit) {

        // super untuk constructor parent
        super(id, nama, email);

        this.levelKelas = levelKelas;
        this.totalKredit = totalKredit;
    }

    // Override method tampilkanProfil
    @Override
    void tampilkanProfil() {
        // super untuk memanggil method parent class
        super.tampilkanProfil();

        System.out.println("Level Kelas : " + levelKelas);
        System.out.println("Total Kredit: " + totalKredit);
    }

    // Method tambahan
    void daftarKursus(String namaKursus) {
        System.out.println(nama + " mendaftar kursus: " + namaKursus);
    }
}

// ======================================
// Main Class
// ======================================

public class Main {

    public static void main(String[] args) {
        
        // Menampilkan Identitas di Atas Output
        System.out.println("Nama  : Rahmadi Subagio");
        System.out.println("NIM   : 552010125009");
        System.out.println("Judul : INHERITANCE & KEYWORD SUPER");
        System.out.println("===================================================\n");

        // Membuat objek Instruktur
        Instruktur instruktur1 = new Instruktur(
                "I001",
                "Bapak Dedi Mulyadi",
                "BandungSelatan@gmail.com",
                "Java Programming",
                4.9
        );

        // Membuat objek Siswa (Nama diganti menjadi Rahmadi)
        Siswa siswa1 = new Siswa(
                "S001",
                "Rahmadi",
                "rahmadisubagio@gmail.com",
                "Intermediate",
                24
        );

        // ==================================
        // Method Instruktur
        // ==================================
        System.out.println("--- Sesi Instruktur ---");
        instruktur1.login();
        instruktur1.tampilkanProfil();
        instruktur1.buatKursus("OOP Java");

        System.out.println();

        // ==================================
        // Method Siswa
        // ==================================
        System.out.println("--- Sesi Siswa ---");
        siswa1.login();
        siswa1.tampilkanProfil();
        siswa1.daftarKursus("OOP Java");
    }
}



// Penggunaan keyword super diperlukan karena
// subclass (Instruktur dan Siswa) mewarisi
// atribut dan method dari superclass Pengguna.
//
// super digunakan untuk:
//
// 1. Memanggil constructor parent class
//    agar atribut id, nama, dan email
//    dapat diinisialisasi langsung dari
//    class Pengguna.
//
// Contoh:
// super(id, nama, email);
//
// 2. Memanggil method parent class yang
//    dioverride, sehingga method pada
//    subclass tetap dapat menggunakan
//    isi method dari superclass.
//
// Contoh:
// super.tampilkanProfil();
//
// Dengan demikian, kode menjadi lebih rapi,
// mengurangi duplikasi kode, dan memanfaatkan
// konsep pewarisan (inheritance) dengan baik.