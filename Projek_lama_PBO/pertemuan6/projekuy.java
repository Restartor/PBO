package pertemuan6;
import java.util.Scanner;

public class projekuy {

    // Data disimpan di level class agar bisa dipakai semua function
    static Scanner input = new Scanner(System.in);
    static String[] nama = new String[50];
    static String[] layanan = new String[50];
    static double[] berat = new double[50];
    static double[] total = new double[50];
    static String[] status = new String[50];
    static int jumlah = 0;

    // ========== FUNCTION DENGAN PARAMETER & RETURN VALUE ==========

    // Parameter: jenis -> Return: nama layanan
    static String getNamaLayanan(int jenis) {
        if (jenis == 1) {
            return "Cuci Kering";
        } else if (jenis == 2) {
            return "Cuci Setrika";
        } else if (jenis == 3) {
            return "Setrika Saja";
        } else {
            return "Tidak valid";
        }
    }

    // Parameter: jenis -> Return: harga per kg
    static double getHargaPerKg(int jenis) {
        switch (jenis) {
            case 1:
                return 5000;
            case 2:
                return 7000;
            case 3:
                return 4000;
            default:
                return 0;
        }
    }

    // Dua parameter: diskon 10% jika berat >= 10 kg
    static double hitungHarga(int jenis, double beratCucian) {
        double hasil = getHargaPerKg(jenis) * beratCucian;
        if (beratCucian >= 10) {
            hasil = hasil - (hasil * 0.1);
        }
        return hasil;
    }

    // Parameter: nilai status -> Return: teks status
    static String getNamaStatus(int pilihan) {
        if (pilihan == 1) {
            return "Proses";
        } else if (pilihan == 2) {
            return "Selesai";
        } else if (pilihan == 3) {
            return "Diambil";
        } else {
            return "";
        }
    }

    // Return: total pendapatan dari pesanan yang sudah diambil
    static double hitungPendapatan() {
        double pendapatan = 0;
        for (int i = 0; i < jumlah; i++) {
            if (status[i].equals("Diambil")) {
                pendapatan = pendapatan + total[i];
            }
        }
        return pendapatan;
    }

    // ========== FUNCTION VOID DENGAN PARAMETER ==========

    // Parameter: index data yang ditampilkan
    static void tampilkanPesanan(int i) {
        System.out.println("\nNo        : " + (i + 1));
        System.out.println("Nama      : " + nama[i]);
        System.out.println("Layanan   : " + layanan[i]);
        System.out.println("Berat     : " + berat[i] + " kg");
        System.out.println("Total     : Rp" + (long) total[i]);
        System.out.println("Status    : " + status[i]);
    }

    // Parameter: nomor pesanan & status baru
    static void ubahStatus(int no, int statusBaru) {
        String teks = getNamaStatus(statusBaru);
        if (teks.equals("")) {
            System.out.println("Pilihan status tidak valid!");
        } else {
            status[no - 1] = teks;
            System.out.println("Status berhasil diubah menjadi " + teks);
        }
    }

    // ========== FUNCTION VOID TANPA PARAMETER ==========

    static void tampilMenu() {
        System.out.println("\n=== SISTEM LAUNDRY ===");
        System.out.println("1. Tambah Pesanan");
        System.out.println("2. Lihat Semua Pesanan");
        System.out.println("3. Ubah Status Pesanan");
        System.out.println("4. Total Pendapatan");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    static void tambahPesanan() {
        if (jumlah >= 50) {
            System.out.println("Data sudah penuh!");
            return;
        }

        System.out.print("Nama pelanggan: ");
        String namaPelanggan = input.nextLine();

        System.out.println("1. Cuci Kering  (Rp5.000/kg)");
        System.out.println("2. Cuci Setrika (Rp7.000/kg)");
        System.out.println("3. Setrika Saja (Rp4.000/kg)");
        System.out.print("Pilih layanan: ");
        int jenis = input.nextInt();

        if (jenis < 1 || jenis > 3) {
            input.nextLine();
            System.out.println("Layanan tidak valid!");
            return;
        }

        System.out.print("Berat (kg): ");
        double beratCucian = input.nextDouble();
        input.nextLine();

        nama[jumlah] = namaPelanggan;
        layanan[jumlah] = getNamaLayanan(jenis);
        berat[jumlah] = beratCucian;
        total[jumlah] = hitungHarga(jenis, beratCucian);
        status[jumlah] = "Proses";
        jumlah++;

        System.out.println("Pesanan berhasil ditambahkan!");
    }

    static void lihatSemua() {
        if (jumlah == 0) {
            System.out.println("Belum ada pesanan.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            tampilkanPesanan(i);
        }
    }

    static void prosesUbahStatus() {
        System.out.print("Nomor pesanan: ");
        int no = input.nextInt();

        if (no < 1 || no > jumlah) {
            input.nextLine();
            System.out.println("Nomor pesanan tidak ditemukan.");
            return;
        }

        System.out.println("1. Proses  2. Selesai  3. Diambil");
        System.out.print("Status baru: ");
        int s = input.nextInt();
        input.nextLine();

        ubahStatus(no, s);
    }

    // ========== MAIN ==========
    public static void main(String[] args) {
        int menu;

        do {
            tampilMenu();
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    tambahPesanan();
                    break;
                case 2:
                    lihatSemua();
                    break;
                case 3:
                    prosesUbahStatus();
                    break;
                case 4:
                    System.out.println("Total pendapatan (pesanan diambil): Rp" + (long) hitungPendapatan());
                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia.");
            }
        } while (menu != 0);

        input.close();
    }
}

class pesanan {
    // Enkapsulasi: atribut dibuat private
    private String nama;
    private String layanan;
    private double berat;
    private double total;
    private String status;

    // Konstruktor
    public pesanan(String nama, String layanan,
                   double berat, double total, String status) {
        this.nama = nama;
        this.layanan = layanan;
        this.berat = berat;
        this.total = total;
        this.status = status;
    }

    // Getter: mengambil nilai atribut
    public String getNama() {
        return nama;
    }

    public String getLayanan() {
        return layanan;
    }

    public double getBerat() {
        return berat;
    }

    public double getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }

    // Setter: mengubah nilai atribut
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLayanan(String layanan) {
        this.layanan = layanan;
    }

    public void setBerat(double berat) {
        if (berat > 0) {
            this.berat = berat;
        }
    }

    public void setTotal(double total) {
        if (total >= 0) {
            this.total = total;
        }
    }

    public void setStatus(String status) {
        if (status.equals("Proses")
                || status.equals("Selesai")
                || status.equals("Diambil")) {
            this.status = status;
        }
    }
}