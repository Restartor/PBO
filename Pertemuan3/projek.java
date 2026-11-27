package Pertemuan3;

import java.util.Scanner;

public class projek {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] judul = new String[20];
        String[] platform = new String[20];
        String[] status = new String[20];
        int jumlah = 0;
        int pilihan = -1;

        do {
            System.out.println("\n=== KOLEKSI GAME PRIBADI ===");
            System.out.println("1 Tambah | 2 Lihat | 3 Ubah status"
                + " | 0 Keluar");
            System.out.print("Pilihan: ");
            if (!input.hasNextInt()) {
                input.nextLine();
                System.out.println("Pilihan harus berupa angka.");
                continue;
            }
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    if (jumlah == judul.length) {
                        System.out.println(
                            "Koleksi penuh, maksimal 20 game.");
                        break;
                    }
                    System.out.print("Judul game: ");
                    String judulBaru = input.nextLine().trim();
                    System.out.print("Platform: ");
                    String platformBaru = input.nextLine().trim();
                    if (judulBaru.isEmpty()
                        || platformBaru.isEmpty()) {
                        System.out.println(
                            "Judul dan platform wajib diisi.");
                        break;
                    }
                    judul[jumlah] = judulBaru;
                    platform[jumlah] = platformBaru;
                    status[jumlah] = "Belum dimainkan";
                    jumlah++;
                    System.out.println("Game berhasil ditambahkan.");
                    break;

                case 2:
                    if (jumlah == 0) {
                        System.out.println("Koleksi masih kosong.");
                    } else {
                        System.out.println("\nDAFTAR KOLEKSI GAME");
                        for (int i = 0; i < jumlah; i++) {
                            System.out.println((i + 1) + ". "
                                + judul[i] + " | " + platform[i]
                                + " | " + status[i]);
                        }
                        System.out.println("Total game: " + jumlah);
                    }
                    break;

                case 3:
                    if (jumlah == 0) {
                        System.out.println("Koleksi masih kosong.");
                        break;
                    }
                    for (int i = 0; i < jumlah; i++) {
                        System.out.println((i + 1) + ". " + judul[i]);
                    }
                    System.out.print("Nomor game: ");
                    if (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println(
                            "Nomor game harus berupa angka.");
                        break;
                    }
                    int nomor = input.nextInt();
                    input.nextLine();
                    if (nomor < 1 || nomor > jumlah) {
                        System.out.println("Nomor game tidak valid.");
                        break;
                    }
                    System.out.println("1 Belum | 2 Sedang"
                        + " | 3 Selesai dimainkan");
                    System.out.print("Kode status: ");
                    if (!input.hasNextInt()) {
                        input.nextLine();
                        System.out.println(
                            "Kode status harus berupa angka.");
                        break;
                    }
                    int kode = input.nextInt();
                    input.nextLine();
                    if (kode == 1) {
                        status[nomor - 1] = "Belum dimainkan";
                    } else if (kode == 2) {
                        status[nomor - 1] = "Sedang dimainkan";
                    } else if (kode == 3) {
                        status[nomor - 1] = "Selesai dimainkan";
                    } else {
                        System.out.println(
                            "Kode status tidak valid.");
                        break;
                    }
                    System.out.println(
                        "Status game berhasil diubah.");
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak valid.");
            }
        } while (pilihan != 0);
        input.close();
    }
}