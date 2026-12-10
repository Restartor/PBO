import java.util.Scanner;

public class BangunDatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // a. Luas Segitiga
        System.out.println("=== Luas Segitiga ===");
        System.out.print("Alas   : ");
        double alas = input.nextDouble();
        System.out.print("Tinggi : ");
        double tinggi = input.nextDouble();
        double luasSegitiga = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga = " + luasSegitiga);

        // b. Luas Persegi Panjang
        System.out.println("\n=== Luas Persegi Panjang ===");
        System.out.print("Panjang : ");
        double panjang = input.nextDouble();
        System.out.print("Lebar   : ");
        double lebar = input.nextDouble();
        double luasPersegiPanjang = panjang * lebar;
        System.out.println("Luas Persegi Panjang = " + luasPersegiPanjang);

        // c. Keliling Lingkaran
        System.out.println("\n=== Keliling Lingkaran ===");
        System.out.print("Jari-jari : ");
        double r = input.nextDouble();
        double kelilingLingkaran = 2 * Math.PI * r;
        System.out.println("Keliling Lingkaran = " + kelilingLingkaran);

        input.close();
    }
}
