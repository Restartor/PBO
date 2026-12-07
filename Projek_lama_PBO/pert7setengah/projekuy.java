package Projek_lama_PBO.pert7setengah;
import java.util.Scanner;

class Game {
    private String judul;
    private String device;
    private String status;

    // setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // getter
    public String getJudul() {
        return judul;
    }

    public String getDevice() {
        return device;
    }

    public String getStatus() {
        return status;
    }
}

public class projekuy {

    // memilih device
    public static String pilihDevice(Scanner input) {
        int pilihan;

        do {
            System.out.println("1. pc");
            System.out.println("2. mobile");
            System.out.println("3. console");
            System.out.print("pilih device: ");

            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("pilihan tidak valid");
            }

        } while (pilihan < 1 || pilihan > 3);

        if (pilihan == 1) {
            return "pc";
        } else if (pilihan == 2) {
            return "mobile";
        } else {
            return "console";
        }
    }

    // memilih status
    public static String pilihStatus(Scanner input) {
        int pilihan;

        do {
            System.out.println("1. belum dimainkan");
            System.out.println("2. sedang dimainkan");
            System.out.println("3. selesai dimainkan");
            System.out.print("pilih status: ");

            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan < 1 || pilihan > 3) {
                System.out.println("pilihan tidak valid");
            }

        } while (pilihan < 1 || pilihan > 3);

        if (pilihan == 1) {
            return "belum dimainkan";
        } else if (pilihan == 2) {
            return "sedang dimainkan";
        } else {
            return "selesai dimainkan";
        }
    }

    // typical calling sequence
    public static void tambahGame(Game game, Scanner input) {
        inputDataGame(game, input);
    }

    // reference variables
    public static void inputDataGame(Game game, Scanner input) {
        System.out.print("judul game: ");
        game.setJudul(input.nextLine());

        // pilih device dari menu
        game.setDevice(pilihDevice(input));

        // pilih status dari menu
        game.setStatus(pilihStatus(input));
    }

    // simple variables
    public static int hitungSisa(int jumlah) {
        int sisa = 10 - jumlah;
        return sisa;
    }

    // reference variables
    public static void lihatGame(Game[] daftarGame, int jumlah) {
        if (jumlah == 0) {
            System.out.println("belum ada game");
        } else {
            for (int i = 0; i < jumlah; i++) {
                System.out.println("game ke-" + (i + 1));
                System.out.println("judul: " + daftarGame[i].getJudul());
                System.out.println("device: " + daftarGame[i].getDevice());
                System.out.println("status: " + daftarGame[i].getStatus());
            }
        }
    }

    // mengubah status melalui referensi objek
    public static void ubahStatus(Game game, String statusBaru) {
        game.setStatus(statusBaru);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // array maksimal 10 game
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
                        Game game = new Game();

                        tambahGame(game, input);

                        daftarGame[jumlahGame] = game;
                        jumlahGame++;

                        System.out.println("game berhasil ditambah");

                        int sisa = hitungSisa(jumlahGame);
                        System.out.println("sisa slot: " + sisa);
                    } else {
                        System.out.println("data sudah penuh");
                    }
                    break;

                case 2:
                    lihatGame(daftarGame, jumlahGame);
                    break;

                case 3:
                    if (jumlahGame == 0) {
                        System.out.println("belum ada game");
                        break;
                    }

                    for (int i = 0; i < jumlahGame; i++) {
                        System.out.println((i + 1) + ". "
                                + daftarGame[i].getJudul());
                    }

                    System.out.print("nomor game: ");
                    int nomor = input.nextInt();
                    input.nextLine();

                    if (nomor > 0 && nomor <= jumlahGame) {
                        String statusBaru = pilihStatus(input);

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
