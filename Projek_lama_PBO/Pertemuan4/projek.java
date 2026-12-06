

import java.util.Scanner;

class Game {
    private String judul;
    private String platform;
    private String status;

    public Game(String judul, String platform) {
        this.judul = judul;
        this.platform = platform;
        this.status = "Belum dimainkan";
    }

    public String getJudul() {
        return judul;
    }

    // return false kalau kode tidak valid
    public boolean ubahStatus(int kode) {
        switch (kode) {
            case 1: status = "Belum dimainkan"; return true;
            case 2: status = "Sedang dimainkan"; return true;
            case 3: status = "Selesai dimainkan"; return true;
            default: return false;
        }
    }

    public void tampil() {
        System.out.println(judul + " | " + platform + " | " + status);
    }
}

public class projek {
    static Scanner input = new Scanner(System.in);
    static Game[] koleksi = new Game[20];
    static int jumlah = 0;

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n=== KOLEKSI GAME PRIBADI ===");
            System.out.println("1 Tambah | 2 Lihat | 3 Ubah status | 0 Keluar");
            System.out.print("Pilihan: ");
            pilihan = bacaAngka();

            switch (pilihan) {
                case 1: tambahGame(); break;
                case 2: lihatKoleksi(); break;
                case 3: ubahStatus(); break;
                case 0: System.out.println("Program selesai."); break;
                default: System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);
        input.close();
    }

    // baca satu baris, ubah ke angka; -1 kalau bukan angka
    static int bacaAngka() {
        try {
            return Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    static void tambahGame() {
        if (jumlah == koleksi.length) {
            System.out.println("Koleksi penuh, maksimal 20 game.");
            return;
        }
        System.out.print("Judul game: ");
        String judul = input.nextLine().trim();
        System.out.print("Platform: ");
        String platform = input.nextLine().trim();

        if (judul.isEmpty() || platform.isEmpty()) {
            System.out.println("Judul dan platform wajib diisi.");
            return;
        }
        koleksi[jumlah++] = new Game(judul, platform);
        System.out.println("Game berhasil ditambahkan.");
    }

    static void lihatKoleksi() {
        if (jumlah == 0) {
            System.out.println("Koleksi masih kosong.");
            return;
        }
        System.out.println("\nDAFTAR KOLEKSI GAME");
        for (int i = 0; i < jumlah; i++) {
            System.out.print((i + 1) + ". ");
            koleksi[i].tampil();
        }
        System.out.println("Total game: " + jumlah);
    }

    static void ubahStatus() {
        if (jumlah == 0) {
            System.out.println("Koleksi masih kosong.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            System.out.println((i + 1) + ". " + koleksi[i].getJudul());
        }
        System.out.print("Nomor game: ");
        int nomor = bacaAngka();
        if (nomor < 1 || nomor > jumlah) {
            System.out.println("Nomor game tidak valid.");
            return;
        }
        System.out.println("1 Belum | 2 Sedang | 3 Selesai dimainkan");
        System.out.print("Kode status: ");
        if (koleksi[nomor - 1].ubahStatus(bacaAngka())) {
            System.out.println("Status game berhasil diubah.");
        } else {
            System.out.println("Kode status tidak valid.");
        }
    }
}