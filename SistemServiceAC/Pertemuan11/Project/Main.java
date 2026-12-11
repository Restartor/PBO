import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pelanggan pelanggan1 = new Pelanggan();
        PesananServis servis1 = new PesananServis();

        boolean dataPelangganTerisi = false;
        boolean pesananTerisi = false;
        boolean berjalan = true;

        try {
            while (berjalan) {

                tampilkanMenu();

                int menu = bacaAngka(input, "Pilih Menu: ");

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
                            System.out.println(
                                "\nInput data pelanggan terlebih dahulu."
                            );
                        }
                        break;

                    case 3:
                        if (dataPelangganTerisi) {
                            tampilkanDataPelanggan(pelanggan1);
                        } else {
                            System.out.println(
                                "\nData pelanggan belum tersedia."
                            );
                        }
                        break;

                    case 4:
                        if (pesananTerisi) {
                            tampilkanDetailPesanan(servis1);
                        } else {
                            System.out.println(
                                "\nBelum ada pesanan servis."
                            );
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
                        demonstrasiPolymorphism();
                        break;

                    case 7:
                        System.out.println(
                            "\nTerima kasih telah menggunakan layanan kami."
                        );
                        berjalan = false;
                        break;

                    default:
                        System.out.println("\nMenu tidak tersedia.");
                }
            }

        } catch (NoSuchElementException e) {
            // Terjadi kalau input ditutup paksa (misal Ctrl+D / Ctrl+Z)
            System.out.println("\nInput dihentikan. Program ditutup.");

        } finally {
            // Selalu dijalankan, mau program normal selesai atau error
            input.close();
        }
    }

    // ==================================================
    // Helper input: ulangi terus sampai user isi angka bulat
    // ==================================================
    public static int bacaAngka(Scanner input, String pesan) {

        while (true) {

            System.out.print(pesan);

            try {
                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat. Coba lagi.");
            }
        }
    }

    // Menu utama
    public static void tampilkanMenu() {

        System.out.println("\n==================================");
        System.out.println("       JASA MAINTENANCE AC");
        System.out.println("==================================");
        System.out.println("1. Input Data Pelanggan");
        System.out.println("2. Buat Pesanan Servis");
        System.out.println("3. Lihat Data Pelanggan");
        System.out.println("4. Lihat Detail Pesanan");
        System.out.println("5. Memory Management");
        System.out.println("6. Demonstrasi Polymorphism");
        System.out.println("7. Keluar");
        System.out.println("==================================");
    }

    // Input data pelanggan (tiap field diulang sampai valid)
    public static void inputDataPelanggan(
        Scanner input, Pelanggan pelanggan
    ) {

        System.out.println("\n--- INPUT DATA PELANGGAN ---");

        while (true) {
            System.out.print("Nama Pelanggan : ");
            try {
                pelanggan.setNama(input.nextLine());
                break;
            } catch (DataTidakValidException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }

        while (true) {
            System.out.print("Alamat         : ");
            try {
                pelanggan.setAlamat(input.nextLine());
                break;
            } catch (DataTidakValidException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }

        while (true) {
            System.out.print("Nomor HP       : ");
            try {
                pelanggan.setNoHP(input.nextLine());
                break;
            } catch (DataTidakValidException e) {
                System.out.println("  ! " + e.getMessage());
            }
        }

        System.out.println("\nData pelanggan berhasil disimpan.");
    }

    // Membuat pesanan dengan Polymorphism + Exception Handling
    public static boolean buatPesanan(
        Scanner input, PesananServis servis
    ) {

        System.out.println("\n--- PILIH JENIS SERVIS ---");
        System.out.println("1. Cuci AC          - mulai Rp75.000");
        System.out.println("2. Tambah Freon     - Rp150.000");
        System.out.println("3. Perbaikan AC     - Rp200.000 (+ biaya survei Rp50.000)");

        try {
            int pilihanServis = bacaAngka(input, "Pilih Layanan: ");

            // Parent class reference
            LayananAC layanan;

            switch (pilihanServis) {

                case 1: {

                    CuciAC cuci = new CuciAC();

                    System.out.print("Cakupan Pembersihan (Indoor/Indoor dan Outdoor): ");
                    cuci.setCakupanPembersihan(input.nextLine());

                    layanan = cuci;

                    break;
                }

                case 2: {

                    TambahFreon freon = new TambahFreon();

                    System.out.print("Jenis Freon: ");
                    freon.setJenisFreon(input.nextLine());

                    layanan = freon;

                    break;
                }

                case 3: {

                    PerbaikanAC perbaikan = new PerbaikanAC();

                    System.out.print("Deskripsi Kerusakan: ");
                    perbaikan.setDeskripsiKerusakan(input.nextLine());

                    layanan = perbaikan;

                    break;
                }

                default:
                    throw new DataTidakValidException(
                        "Pilihan layanan tidak tersedia."
                    );
            }

            int jumlahAC = bacaAngka(input, "Jumlah Unit AC: ");

            // Urutan: yang bisa gagal divalidasi dulu supaya data lama tidak setengah berubah
            servis.setJumlahAC(jumlahAC);
            servis.setLayanan(layanan);
            servis.setKodeServis("SVC001");

            System.out.println("\nPesanan servis berhasil dibuat.");

            return true;

        } catch (DataTidakValidException e) {
            System.out.println("\nPesanan gagal: " + e.getMessage());
            return false;
        }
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

    // Demonstrasi Polymorphism: satu tipe parent, banyak bentuk child
    public static void demonstrasiPolymorphism() {

        System.out.println("\n==================================");
        System.out.println("   DEMONSTRASI POLYMORPHISM");
        System.out.println("==================================");

        CuciAC cuci = new CuciAC();
        cuci.setCakupanPembersihan("Indoor dan Outdoor");

        TambahFreon freon = new TambahFreon();
        freon.setJenisFreon("R32");

        PerbaikanAC perbaikan = new PerbaikanAC();
        perbaikan.setDeskripsiKerusakan("AC tidak dingin");

        // Satu list bertipe parent, isinya objek child yang berbeda-beda
        List<LayananAC> daftarLayanan = new ArrayList<>();
        daftarLayanan.add(cuci);
        daftarLayanan.add(freon);
        daftarLayanan.add(perbaikan);

        int jumlahUnit = 2;

        for (LayananAC layanan : daftarLayanan) {

            System.out.println("\n--------------------------");

            // Overriding: yang dipanggil tampilkanInfo() milik objek aslinya
            layanan.tampilkanInfo();

            System.out.println(
                "Biaya " + jumlahUnit + " unit          : Rp"
                + layanan.hitungBiaya(jumlahUnit)
            );

            // Overloading: hitungBiaya dengan parameter tambahan (diskon)
            System.out.println(
                "Biaya " + jumlahUnit + " unit diskon 10%: Rp"
                + layanan.hitungBiaya(jumlahUnit, 10)
            );
        }

        System.out.println("\n==================================");
        System.out.println("   DEMONSTRASI SELESAI");
        System.out.println("==================================");
    }

    // Demonstrasi Memory Management
    public static void demonstrasiMemoryManagement(
        Pelanggan pelanggan, PesananServis servis
    ) {

        System.out.println("\n==================================");
        System.out.println("   DEMONSTRASI MEMORY MANAGEMENT");
        System.out.println("==================================");

        // Reference Variables
        System.out.println("\n--- REFERENCE VARIABLES ---");

        Pelanggan referensiPelanggan = pelanggan;
        LayananAC referensiLayanan = servis.getLayanan();

        System.out.println(
            "Nama Pelanggan : " + referensiPelanggan.getNama()
        );

        System.out.println(
            "Nama Layanan   : " + referensiLayanan.getNamaLayanan()
        );

        System.out.println(
            "Referensi Pelanggan sama: " +
            (referensiPelanggan == pelanggan)
        );

        System.out.println(
            "Referensi Layanan sama: " +
            (referensiLayanan == servis.getLayanan())
        );

        // Simple Variables
        System.out.println("\n--- SIMPLE VARIABLES ---");

        int jumlahAC = servis.getJumlahAC();

        double hargaPerUnit = referensiLayanan.getHargaPerUnit();

        double totalBiaya = servis.hitungTotalBiaya();

        System.out.println("Jumlah AC      : " + jumlahAC);
        System.out.println("Harga Per Unit : Rp" + hargaPerUnit);
        System.out.println("Total Biaya    : Rp" + totalBiaya);

        // Typical Calling Sequence
        System.out.println("\n--- TYPICAL CALLING SEQUENCE ---");

        System.out.println("1. main() memanggil demonstrasiMemoryManagement().");
        System.out.println("2. Method demonstrasiMemoryManagement() dijalankan.");
        System.out.println("3. Method memanggil getter pelanggan dan layanan.");
        System.out.println("4. Nilai dikembalikan oleh masing-masing getter.");
        System.out.println("5. Perhitungan total biaya dilakukan.");
        System.out.println("6. Method selesai dan kembali ke main().");

        System.out.println("\n==================================");
        System.out.println("   DEMONSTRASI SELESAI");
        System.out.println("==================================");
    }
}
