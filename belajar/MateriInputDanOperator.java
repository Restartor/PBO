package belajar;


import java.util.Scanner;

public class MateriInputDanOperator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Angka pertama: ");
        int angkaPertama = input.nextInt();
        System.out.print("Angka kedua: ");
        int angkaKedua = input.nextInt();

        System.out.println("Tambah: " + (angkaPertama + angkaKedua));
        System.out.println("Kurang: " + (angkaPertama - angkaKedua));
        System.out.println("Kali: " + (angkaPertama * angkaKedua));
        System.out.println("Sisa bagi: " + (angkaPertama % angkaKedua));

        if (angkaKedua != 0) {
            System.out.println("Bagi: " + ((double) angkaPertama / angkaKedua));
        } else {
            System.out.println("Bagi: tidak dapat membagi dengan nol");
        }

        input.close();
    }
}