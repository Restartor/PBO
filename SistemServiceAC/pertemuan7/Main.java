
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Reference variables
        Pelanggan pelanggan1 = new Pelanggan();
        PesananServis servis1 = new PesananServis();

        // Simple variables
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
                    if (dataPelangganTerisi && pesananTerisi) {
                        demonstrasiMemoryManagement(pelanggan1, servis1);
                    } else {
                        System.out.println(
                            "\nInput pelanggan dan pesanan terlebih dahulu."
                        );
                    }
                    break;

                case 6:
                    System.out.println("\nTerima kasih telah menggunakan layanan kami.");
                    berjalan = false;
                    break;

                default:
                    System.out.println("\nMenu tidak tersedia.");
            }
        }

        input.close();
    }

    // Menampilkan menu
    public static void tampilkanMenu() {

        System.out.println("\n==================================");
        System.out.println("       JASA MAINTENANCE AC");
        System.out.println("==================================");
        System.out.println("1. Input Data Pelanggan");
        System.out.println("2. Buat Pesanan Servis");
        System.out.println("3. Lihat Data Pelanggan");
        System.out.println("4. Lihat Detail Pesanan");
        System.out.println("5. Demonstrasi Memory Management");
        System.out.println("6. Keluar");
        System.out.println("==================================");
    }

    // Input pelanggan
    public static void inputDataPelanggan(
        Scanner input, Pelanggan pelanggan
    ) {

        System.out.println("\n--- INPUT DATA PELANGGAN ---");

        System.out.print("Nama Pelanggan : ");
        pelanggan.setNama(input.nextLine());

        System.out.print("Alamat         : ");
        pelanggan.setAlamat(input.nextLine());

        System.out.print("Nomor HP       : ");
        pelanggan.setNoHP(input.nextLine());

        System.out.println("\nData pelanggan berhasil disimpan.");
    }

    // Membuat pesanan servis
    public static boolean buatPesanan(
        Scanner input, PesananServis servis
    ) {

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

        servis.setKodeServis("SVC001");
        servis.setJenisServis(jenisServis);
        servis.setJumlahAC(jumlahAC);
        servis.setHargaPerUnit(hargaPerUnit);

        System.out.println("\nPesanan servis berhasil dibuat.");

        return true;
    }

    // Menampilkan data pelanggan
    public static void tampilkanDataPelanggan(Pelanggan pelanggan) {

        System.out.println("\n--- DATA PELANGGAN ---");
        pelanggan.tampilkanData();
    }

    // Menampilkan detail pesanan
    public static void tampilkanDetailPesanan(PesananServis servis) {

        System.out.println("\n--- DETAIL PESANAN SERVIS ---");
        servis.tampilkanData();
    }

    // Demonstrasi Memory Management
    public static void demonstrasiMemoryManagement(
        Pelanggan pelanggan, PesananServis servis
    ) {

        System.out.println("\n==================================");
        System.out.println("   DEMONSTRASI MEMORY MANAGEMENT");
        System.out.println("==================================");

        // 1. Reference Variables dalam Call Frame
        System.out.println("\n--- REFERENCE VARIABLES ---");

        Pelanggan referensiPelanggan = pelanggan;
        PesananServis referensiServis = servis;

        System.out.println("Nama Pelanggan: " +
            referensiPelanggan.getNama());

        System.out.println("Jenis Servis  : " +
            referensiServis.getJenisServis());

        System.out.println("Pelanggan menunjuk object yang sama: " +
            (referensiPelanggan == pelanggan));

        System.out.println("Servis menunjuk object yang sama: " +
            (referensiServis == servis));

        // 2. Simple Variables dalam Call Frame
        System.out.println("\n--- SIMPLE VARIABLES ---");

        int jumlahAC = referensiServis.getJumlahAC();

        double hargaPerUnit =
            referensiServis.getHargaPerUnit();

        double totalBiaya = jumlahAC * hargaPerUnit;

        System.out.println("Jumlah AC      : " + jumlahAC);
        System.out.println("Harga Per Unit : Rp" + hargaPerUnit);
        System.out.println("Total Biaya    : Rp" + totalBiaya);

        // 3. Typical Calling Sequence
        System.out.println("\n--- TYPICAL CALLING SEQUENCE ---");

        System.out.println("1. main() memanggil demonstrasiMemoryManagement().");

        System.out.println("2. Method demonstrasiMemoryManagement() dijalankan.");

        System.out.println("3. Method memanggil getNama() dan getJenisServis().");

        System.out.println("4. Method memanggil getJumlahAC() dan getHargaPerUnit().");

        System.out.println("5. Nilai dikembalikan oleh masing-masing getter.");

        System.out.println("6. Perhitungan total biaya dilakukan.");

        System.out.println("7. Method selesai dan kembali ke main().");

        System.out.println("\n==================================");
        System.out.println("   DEMONSTRASI SELESAI");
        System.out.println("==================================");
    }
}
