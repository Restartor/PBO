package belajar;


import java.util.Scanner;

public class MateriPercabangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Nilai: ");
        double nilai = input.nextDouble();

        if (nilai >= 80) {
            System.out.println("Grade A");
        } else if (nilai >= 70) {
            System.out.println("Grade B");
        } else if (nilai >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Grade D");
        }

        System.out.print("Pilihan menu (1-3): ");
        int pilihan = input.nextInt();
        switch (pilihan) {
            case 1:
                System.out.println("Tambah");
                break;
            case 2:
                System.out.println("Edit");
                break;
            case 3:
                System.out.println("Hapus");
                break;
            default:
                System.out.println("Pilihan tidak tersedia");
        }

        input.close();
    }
}

