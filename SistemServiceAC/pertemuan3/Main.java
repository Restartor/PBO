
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

            System.out.println("\n==================================");
            System.out.println("       JASA MAINTENANCE AC");
            System.out.println("==================================");
            System.out.println("1. Input Data Pelanggan");
            System.out.println("2. Buat Pesanan Servis");
            System.out.println("3. Lihat Data Pelanggan");
            System.out.println("4. Lihat Detail Pesanan");
            System.out.println("5. Keluar");
            System.out.println("==================================");
            System.out.print("Pilih Menu: ");

            int menu = input.nextInt();
            input.nextLine();

            switch (menu) {

                case 1:
                    System.out.println("\n--- INPUT DATA PELANGGAN ---");

                    System.out.print("Nama Pelanggan : ");
                    pelanggan1.nama = input.nextLine();

                    System.out.print("Alamat         : ");
                    pelanggan1.alamat = input.nextLine();

                    System.out.print("Nomor HP       : ");
                    pelanggan1.noHP = input.nextLine();

                    dataPelangganTerisi = true;

                    System.out.println("\nData pelanggan berhasil disimpan.");
                    break;

                case 2:
                    if (dataPelangganTerisi) {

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
                        }

                        if (pilihanServis >= 1 && pilihanServis <= 3) {

                            System.out.print("Jumlah Unit AC: ");
                            int jumlahAC = input.nextInt();

                            if (jumlahAC > 0) {
                                servis1.kodeServis = "SVC001";
                                servis1.jenisServis = jenisServis;
                                servis1.hargaPerUnit = hargaPerUnit;
                                servis1.jumlahAC = jumlahAC;

                                pesananTerisi = true;

                                System.out.println("\nPesanan servis berhasil dibuat.");
                            } else {
                                System.out.println("Jumlah AC harus lebih dari 0.");
                            }
                        }

                    } else {
                        System.out.println("\nInput data pelanggan terlebih dahulu.");
                    }
                    break;

                case 3:
                    if (dataPelangganTerisi) {
                        System.out.println("\n--- DATA PELANGGAN ---");
                        pelanggan1.tampilkanData();
                    } else {
                        System.out.println("\nData pelanggan belum tersedia.");
                    }
                    break;

                case 4:
                    if (pesananTerisi) {
                        System.out.println("\n--- DETAIL PESANAN SERVIS ---");
                        servis1.tampilkanData();
                    } else {
                        System.out.println("\nBelum ada pesanan servis.");
                    }
                    break;

                case 5:
                    System.out.println("\nTerima kasih telah menggunakan layanan kami.");
                    berjalan = false;
                    break;

                default:
                    System.out.println("\nMenu tidak tersedia. Silakan pilih kembali.");
            }
        }

        input.close();
    }
}
