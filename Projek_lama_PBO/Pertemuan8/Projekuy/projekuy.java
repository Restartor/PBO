package Projek_lama_PBO.Pertemuan8.Projekuy;

import java.util.Scanner;

class Game {
    private String judul;
    private String device;
    private String status;

    // setter untuk mengubah data game
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // getter untuk mengambil data game
    public String getJudul() {
        return judul;
    }

    public String getDevice() {
        return device;
    }

    public String getStatus() {
        return status;
    }

    public String getJenisGame() {
        return "Game umum";
    }
}

// hierarchical inheritance: beberapa subclass mewarisi Game
class ConsoleGame extends Game {
    @Override
    public String getJenisGame() {
        return "Console";
    }
}

class PCGame extends Game {
    @Override
    public String getJenisGame() {
        return "PC";
    }
}

class MobileGame extends Game {
    @Override
    public String getJenisGame() {
        return "Mobile";
    }
}

public class projekuy {

    // typical calling sequence
    // method ini memanggil method inputDataGame
    public static void tambahGame(Game game, Scanner input) {
        System.out.println("tambah game");
        inputDataGame(game, input);
    }

    // reference variables
    // objek game dikirim sebagai parameter
    public static void inputDataGame(Game game, Scanner input) {
        System.out.print("judul game: ");
        game.setJudul(input.nextLine());

        System.out.print("device: ");
        game.setDevice(input.nextLine());

        System.out.print("status: ");
        game.setStatus(input.nextLine());
    }

    // simple variables
    // jumlah game dikirim sebagai nilai int
    public static int hitungSisa(int jumlah) {
        int sisa = 10 - jumlah;
        return sisa;
    }

    // reference variables
    // array game dikirim ke method
    public static void lihatGame(Game[] daftarGame, int jumlah) {
        if (jumlah == 0) {
            System.out.println("belum ada game");
        } else {
            for (int i = 0; i < jumlah; i++) {
                System.out.println("game ke-" + (i + 1));
                System.out.println("jenis: " + daftarGame[i].getJenisGame());
                System.out.println("judul: " + daftarGame[i].getJudul());
                System.out.println("device: " + daftarGame[i].getDevice());
                System.out.println("status: " + daftarGame[i].getStatus());
            }
        }
    }

    // reference variables
    // perubahan status dilakukan pada objek yang sama
    public static void ubahStatus(Game game, String statusBaru) {
        game.setStatus(statusBaru);
    }

    // memilih subclass Game (hierarchical inheritance)
    public static Game buatGame(Scanner input) {
        System.out.println("jenis game: 1. console  2. PC  3. mobile");
        System.out.print("pilihan jenis: ");
        int jenis = input.nextInt();
        input.nextLine();

        switch (jenis) {
            case 1:
                return new ConsoleGame();
            case 2:
                return new PCGame();
            case 3:
                return new MobileGame();
            default:
                System.out.println("jenis tidak valid, menggunakan game umum");
                return new Game();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // array menyimpan maksimal 10 objek game
        Game[] daftarGame = new Game[10];

        int jumlahGame = 0;
        int pilihan = 0;

        do {
            System.out.println("\n1. tambah game");
            System.out.println("2. lihat game");
            System.out.println("3. ubah status");
            System.out.println("0. keluar");
            System.out.print("pilihan: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    if (jumlahGame < 10) {

                        // membuat objek baru
                        Game game = buatGame(input);

                        // memanggil method tambahGame
                        tambahGame(game, input);

                        // menyimpan referensi objek ke array
                        daftarGame[jumlahGame] = game;
                        jumlahGame++;

                        System.out.println("game berhasil ditambah");

                        // memanggil method simple variables
                        int sisa = hitungSisa(jumlahGame);
                        System.out.println("sisa slot: " + sisa);

                    } else {
                        System.out.println("data sudah penuh");
                    }
                    break;

                case 2:
                    // memanggil method dengan referensi array
                    lihatGame(daftarGame, jumlahGame);
                    break;

                case 3:
                    System.out.print("nomor game: ");
                    int nomor = input.nextInt();
                    input.nextLine();

                    if (nomor > 0 && nomor <= jumlahGame) {
                        System.out.print("status baru: ");
                        String statusBaru = input.nextLine();

                        // mengirim referensi objek ke method
                        ubahStatus(daftarGame[nomor - 1], statusBaru);

                        System.out.println("status berhasil diubah");
                    } else {
                        System.out.println("game tidak ditemukan");
                    }
                    break;

                case 0:
                    System.out.println("program selesai");
                    break;

                default:
                    System.out.println("pilihan tidak valid");
            }

        } while (pilihan != 0);

        input.close();
    }
}
