// ======================================
// CPMK 2 - Studi Kasus Integratif
// Overloading, Overriding & Polimorfisme
// ======================================

// 1. Superclass MenuItem
class MenuItem {
    protected String nama;
    protected double hargaDasar;

    // Constructor
    public MenuItem(String nama, double hargaDasar) {
        this.nama = nama;
        this.hargaDasar = hargaDasar;
    }

    // Method hitungHarga dasar
    public double hitungHarga() {
        return hargaDasar;
    }

    // OVERLOADING: Method cetakStruk 1 (tanpa parameter - cetak ringkas)
    public void cetakStruk() {
        // Menggunakan printf untuk merapikan jarak dan memformat angka
        System.out.printf("%-22s Rp %,10.0f\n", nama, hitungHarga());
    }

    // OVERLOADING: Method cetakStruk 2 (dengan parameter - cetak + catatan)
    public void cetakStruk(String catatan) {
        System.out.printf("%-22s Rp %,10.0f\n", nama, hitungHarga());
        System.out.println("  ↳ Catatan: " + catatan);
    }
}

// ======================================
// 2. Subclass Makanan
class Makanan extends MenuItem {
    private double pajak; // Contoh: 0.10 untuk 10%

    public Makanan(String nama, double hargaDasar, double pajak) {
        super(nama, hargaDasar);
        this.pajak = pajak;
    }

    // OVERRIDING: Mengubah implementasi hitungHarga khusus untuk Makanan
    @Override
    public double hitungHarga() {
        return hargaDasar * (1 + pajak);
    }
}

// ======================================
// 3. Subclass Minuman
class Minuman extends MenuItem {
    private String ukuran; // "S", "M", "L"

    public Minuman(String nama, double hargaDasar, String ukuran) {
        super(nama, hargaDasar);
        this.ukuran = ukuran;
    }

    // OVERRIDING: Mengubah implementasi hitungHarga khusus untuk Minuman
    @Override
    public double hitungHarga() {
        double multiplier = 1.0;
        if (ukuran.equalsIgnoreCase("S")) {
            multiplier = 1.0;
        } else if (ukuran.equalsIgnoreCase("M")) {
            multiplier = 1.3;
        } else if (ukuran.equalsIgnoreCase("L")) {
            multiplier = 1.6;
        }
        return hargaDasar * multiplier;
    }
}

// ======================================
// Main Class
// ======================================
public class Main {
    public static void main(String[] args) {
        // Tampilan Identitas di Atas Output
        System.out.println("Nama  : Rahmadi Subagio");
        System.out.println("NIM   : 552010125009");
        System.out.println("Program : Overloading, Overriding & Polimorfisme");
        System.out.println("===================================================\n");

        // b) Buat array/list bertipe MenuItem berisi campuran Makanan dan Minuman
        MenuItem[] pesanan = new MenuItem[4];
        
        pesanan[0] = new Makanan("Nasi Goreng Spesial", 25000, 0.10); // Pajak 10%
        pesanan[1] = new Minuman("Es Teh Manis", 5000, "L");          // Ukuran L (multiplier 1.6)
        pesanan[2] = new Makanan("Ayam Bakar Madu", 30000, 0.10);     // Pajak 10%
        pesanan[3] = new Minuman("Kopi Hitam", 10000, "S");           // Ukuran S (multiplier 1.0)

        double totalTagihan = 0;

        // Desain Header Struk yang Profesional
        System.out.println("=======================================");
        System.out.println("       STRUK PEMBAYARAN RESTORAN       ");
        System.out.println("=======================================");
        System.out.println("Rincian Pesanan:");
        System.out.println("---------------------------------------");
        
        // Iterasi array
        for (int i = 0; i < pesanan.length; i++) {
            
            // c) PENJELASAN POLIMORFISME:
            // Polimorfisme terjadi di sini. Meskipun bertipe 'MenuItem', metode 
            // hitungHarga() yang dipanggil menyesuaikan objek aslinya (Makanan/Minuman).
            totalTagihan += pesanan[i].hitungHarga();
            
            // Demonstrasi pemanggilan cetakStruk() yang di-Overloading
            if (i == 0) {
                pesanan[i].cetakStruk("Pedas, karetnya dua"); 
            } else if (i == 1) {
                pesanan[i].cetakStruk("Es nya dipisah");
            } else {
                pesanan[i].cetakStruk(); 
            }
        }

        // Desain Footer Struk
        System.out.println("---------------------------------------");
        System.out.printf("%-22s Rp %,10.0f\n", "TOTAL TAGIHAN", totalTagihan);
        System.out.println("=======================================");
        System.out.println("     Terima Kasih Atas Kunjungan Anda  ");
        System.out.println("=======================================");
    }
}