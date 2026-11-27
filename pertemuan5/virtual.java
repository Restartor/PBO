
import java.util.Scanner;

class game {
    String judul;
    String device;
    String status;
}

public class virtual {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        game[] koleksi = new game[50];
        int pilihan, jumlah = 0;

        do {
            System.out.println("\n=== KOLEKSI GAME ===");
            System.out.println("1. Tambah Game");
            System.out.println("2. Lihat Game");
            System.out.println("0. Keluar");
            System.out.print("Pilihan: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    if (jumlah >= 50) {
                        System.out.println("Koleksi penuh!");
                        break;
                    }
                    game data = new game();
                    System.out.print("Judul Game: ");
                    data.judul = input.nextLine();
                    System.out.print("Device: ");
                    data.device = input.nextLine();
                    data.status = "Belum dimainkan";

                    koleksi[jumlah] = data;
                    jumlah++;
                    System.out.println("Game berhasil ditambahkan!");
                    break;

                case 2:
                    if (jumlah == 0) {
                        System.out.println("Koleksi kosong.");
                    } else {
                        System.out.println("\n=== DAFTAR GAME ===");
                        for (int i = 0; i < jumlah; i++) {
                            System.out.println((i + 1) + ". " + koleksi[i].judul);
                            System.out.println("Device: " + koleksi[i].device);
                            System.out.println("Status: " + koleksi[i].status);
                        }
                    }
                    break;

                case 0:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }
}
