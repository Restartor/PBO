package Projek_lama_PBO.pertemuan5;
import java.util.Scanner;

class Game {
    String judul, platform;
    void tambah(String j, String p) {
        judul = j;
        platform = p;
    }
    void tampil() {
        System.out.println("\n=== DATA GAME ===");
        System.out.println("Judul    : " + judul);
        System.out.println("Platform : " + platform);
        System.out.println("Status   : Belum dimainkan");
    }
}

public class projek {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Game game = new Game();
        int pilih;
        boolean ada = false;

        do {
            System.out.println("\n=== KOLEKSI GAME PRIBADI ===");
            System.out.println("1. Tambah Game\n2. Lihat Game\n0. Keluar");
            System.out.print("Pilihan: ");
            pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                System.out.print("Judul Game: ");
                String j = input.nextLine();
                System.out.print("Platform: ");
                String p = input.nextLine();
                game.tambah(j, p);
                ada = true;
                System.out.println("Game berhasil ditambahkan!");
            } else if (pilih == 2) {
                if (ada) game.tampil();
                else System.out.println("Koleksi masih kosong.");
            } else if (pilih == 0) {
                System.out.println("Program selesai.");
            }
        } while (pilih != 0);
        input.close();
    }
}



// Mulai program

// Membuat class Game untuk menyimpan data game

// Menyiapkan variabel judul dan platform

// Membuat method tambah untuk memasukkan data game

// Membuat method tampil untuk menampilkan informasi game

// Membuat objek Game dan Scanner untuk input pengguna

// Menyiapkan variabel pilihan dan status keberadaan game

// Menampilkan menu utama:
// 1. Tambah Game
// 2. Lihat Game
// 0. Keluar

// Meminta pengguna memilih menu

// Jika memilih 1:
// Meminta input judul dan platform game
// Menyimpan data game
// Menandai bahwa game sudah tersedia
// Menampilkan pesan berhasil ditambahkan

// Jika memilih 2:
// Memeriksa apakah data game tersedia
// Jika tersedia, tampilkan informasi game
// Jika tidak, tampilkan koleksi masih kosong

// Jika memilih 0:
// Menampilkan pesan program selesai

// Jika pilihan tidak sesuai:
// Menampilkan pesan pilihan tidak valid

// Mengulangi menu selama pilihan bukan 0

// Menutup Scanner

// Selesai
