// ======================================
// CPMK 1
// Class, Object, Constructor & Method
// ======================================

class Produk {

    // Atribut
    String kodeProduk;
    String namaProduk;
    double hargaSatuan;
    int stok;

    // Constructor Default
    Produk() {
        kodeProduk = "";
        namaProduk = "";
        hargaSatuan = 0;
        stok = 0;
    }

    // Constructor Berparameter
    Produk(String kodeProduk, String namaProduk,
           double hargaSatuan, int stok) {

        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.hargaSatuan = hargaSatuan;
        this.stok = stok;
    }

    // Method tampilkan info
    void tampilkanInfo() {

        System.out.println("Kode Produk  : " + kodeProduk);
        System.out.println("Nama Produk  : " + namaProduk);
        System.out.println("Harga Satuan : " + hargaSatuan);
        System.out.println("Stok         : " + stok);

        System.out.println("---------------------------");
    }

    // Method tambah stok
    void tambahStok(int jumlah) {

        if (jumlah > 0) {

            stok += jumlah;
            System.out.println("Stok berhasil ditambah.");

        } else {

            System.out.println("Jumlah harus lebih dari 0.");
        }
    }

    // Method kurangi stok
    void kurangiStok(int jumlah) {

        if (jumlah <= stok) {

            stok -= jumlah;
            System.out.println("Stok berhasil dikurangi.");

        } else {

            System.out.println("Stok tidak mencukupi.");
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        // Objek menggunakan constructor default
        Produk p1 = new Produk();

        // Objek menggunakan constructor berparameter
        Produk p2 = new Produk(
                "P001",
                "Laptop ASUS",
                7500000,
                10
        );

        // Menampilkan data produk
        p1.tampilkanInfo();
        p2.tampilkanInfo();

        // Menambah stok
        p2.tambahStok(5);

        // Mengurangi stok
        p2.kurangiStok(3);

        // Menampilkan hasil akhir
        p2.tampilkanInfo();
    }
}