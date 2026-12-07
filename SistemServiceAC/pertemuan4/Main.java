
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pelanggan pelanggan1 = new Pelanggan();
        PesananServis servis1 = new PesananServis();

        boolean dataPelangganTerisi = false;
        boolean pesananTerisi = false;
        boolean berjalan = true;

        while (berjalan) {

            tampilkanMenu();

            System.out.print("Pilih Menu: ");
            int menu = input.nextInt();
            input.nextLine();

            switch (menu) {

                case 1:
                    inputDataPelanggan(input, pelanggan1);
                    dataPelangganTerisi = true;
                    break;

                case 2:
                    if (dataPelangganTerisi) {

                        boolean berhasil = buatPesanan(input, servis1);

                        if (berhasil) {
                            pesananTerisi = true;
                        }

                    } else {
                        System.out.println("\nInput data pelanggan terlebih dahulu.");
                    }
                    break;

                case 3:
                    if (dataPelangganTerisi) {
                        tampilkanDataPelanggan(pelanggan1);
                    } else {
                        System.out.println("\nData pelanggan belum tersedia.");
                    }
                    break;

                case 4:
                    if (pesananTerisi) {
                        tampilkanDetailPesanan(servis1);
                    } else {
                        System.out.println("\nBelum ada pesanan servis.");
                    }
                    break;

                case 5:
                    System.out.println("\nTerima kasih telah menggunakan layanan kami.");
                    berjalan = false;
                    break;

                default:
                    System.out.println("\nMenu tidak tersedia.");
            }
        }

        input.close();
    }

    // Method untuk menampilkan menu utama
    public static void tampilkanMenu() {

        System.out.println("\n==================================");
        System.out.println("       JASA MAINTENANCE AC");
        System.out.println("==================================");
        System.out.println("1. Input Data Pelanggan");
        System.out.println("2. Buat Pesanan Servis");
        System.out.println("3. Lihat Data Pelanggan");
        System.out.println("4. Lihat Detail Pesanan");
        System.out.println("5. Keluar");
        System.out.println("==================================");
    }

    // Method dengan parameter Scanner dan Pelanggan
    public static void inputDataPelanggan(Scanner input, Pelanggan pelanggan) {

        System.out.println("\n--- INPUT DATA PELANGGAN ---");

        System.out.print("Nama Pelanggan : ");
        pelanggan.nama = input.nextLine();

        System.out.print("Alamat         : ");
        pelanggan.alamat = input.nextLine();

        System.out.print("Nomor HP       : ");
        pelanggan.noHP = input.nextLine();

        System.out.println("\nData pelanggan berhasil disimpan.");
    }

    // Method dengan parameter dan return value
    public static boolean buatPesanan(Scanner input, PesananServis servis) {

        System.out.println("\n--- PILIH JENIS SERVIS ---");
        System.out.println("1. Cuci AC          - Rp75.000");
        System.out.println("2. Tambah Freon     - Rp150.000");
        System.out.println("3. Perbaikan AC     - Rp200.000");

        System.out.print("Pilih Layanan: ");
        int pilihanServis = input.nextInt();

        String jenisServis = "";
        double hargaPerUnit = 0;

        switch (pilihanServis) {

            case 1:
                jenisServis = "Cuci AC";
                hargaPerUnit = 75000;
                break;

            case 2:
                jenisServis = "Tambah Freon";
                hargaPerUnit = 150000;
                break;

            case 3:
                jenisServis = "Perbaikan AC";
                hargaPerUnit = 200000;
                break;

            default:
                System.out.println("Pilihan layanan tidak tersedia.");
                return false;
        }

        System.out.print("Jumlah Unit AC: ");
        int jumlahAC = input.nextInt();

        if (jumlahAC <= 0) {
            System.out.println("Jumlah AC harus lebih dari 0.");
            return false;
        }

        servis.kodeServis = "SVC001";
        servis.jenisServis = jenisServis;
        servis.jumlahAC = jumlahAC;
        servis.hargaPerUnit = hargaPerUnit;

        System.out.println("\nPesanan servis berhasil dibuat.");

        return true;
    }

    // Method dengan parameter object Pelanggan
    public static void tampilkanDataPelanggan(Pelanggan pelanggan) {

        System.out.println("\n--- DATA PELANGGAN ---");
        pelanggan.tampilkanData();
    }

    // Method dengan parameter object PesananServis
    public static void tampilkanDetailPesanan(PesananServis servis) {

        System.out.println("\n--- DETAIL PESANAN SERVIS ---");
        servis.tampilkanData();
    }
}
