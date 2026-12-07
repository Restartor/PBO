
public class Main {
    public static void main(String[] args) {

        // Membuat object pelanggan
        Pelanggan pelanggan1 = new Pelanggan();

        pelanggan1.nama = "Andi Saputra";
        pelanggan1.alamat = "Tangerang";
        pelanggan1.noHP = "081234567890";

        // Membuat object pesanan servis
        PesananServis servis1 = new PesananServis();

        servis1.kodeServis = "SVC001";
        servis1.jenisServis = "Cuci AC";
        servis1.jumlahAC = 2;
        servis1.hargaPerUnit = 75000;

        // Menampilkan informasi sistem
        System.out.println("==================================");
        System.out.println("      JASA MAINTENANCE AC");
        System.out.println("==================================");

        System.out.println("\n--- DATA PELANGGAN ---");
        pelanggan1.tampilkanData();

        System.out.println("\n--- DATA PESANAN SERVIS ---");
        servis1.tampilkanData();

        System.out.println("==================================");
        System.out.println("Pesanan berhasil dicatat.");
        System.out.println("==================================");

    }
}
