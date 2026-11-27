package pertemuan6;
import java.util.Scanner;



class Game {
    private String judul;
    private String device;
    private String status;

    // Setter
    public void setJudul(String judul) {
        this.judul = judul;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Getter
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

public class virtualgame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Game[] daftarGame = new Game[10];
        int jumlahGame = 0;
        int pilihan = 0;

        do {
            System.out.println("\n=== DATA GAME ===");
            System.out.println("1. Tambah Game");
            System.out.println("2. Lihat Game");
            System.out.println("3. Ubah Status");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    if (jumlahGame < 10) {
                        Game game = new Game();

                        System.out.print("Judul Game: ");
                        game.setJudul(input.nextLine());

                        System.out.print("Device: ");
                        game.setDevice(input.nextLine());

                        System.out.print("Status: ");
                        game.setStatus(input.nextLine());

                        daftarGame[jumlahGame] = game;
                        jumlahGame++;

                        System.out.println("Game berhasil ditambah!");
                    } else {
                        System.out.println("Data sudah penuh!");
                    }
                    break;

                case 2:
                    System.out.println("\n=== DAFTAR GAME ===");

                    for (int i = 0; i < jumlahGame; i++) {
                        System.out.println("\nGame ke-" + (i + 1));
                        System.out.println("Judul: " + daftarGame[i].getJudul());
                        System.out.println("Device: " + daftarGame[i].getDevice());
                        System.out.println("Status: " + daftarGame[i].getStatus());
                    }
                    break;

                case 3:
                    System.out.print("Nomor Game: ");
                    int nomor = input.nextInt();
                    input.nextLine();

                    if (nomor > 0 && nomor <= jumlahGame) {
                        System.out.print("Status Baru: ");
                        String statusBaru = input.nextLine();

                        daftarGame[nomor - 1].setStatus(statusBaru);

                        System.out.println("Status berhasil diubah!");
                    } else {
                        System.out.println("Game tidak ditemukan!");
                    }
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }
}