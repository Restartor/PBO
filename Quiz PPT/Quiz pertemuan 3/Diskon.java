import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan total pembelian (Rp) : ");
        double total = input.nextDouble();

        double persenDiskon;
        if (total >= 500000) {
            persenDiskon = 20;
        } else if (total >= 200000) {
            persenDiskon = 10;
        } else if (total >= 100000) {
            persenDiskon = 5;
        } else {
            persenDiskon = 0;
        }

        double potongan = total * persenDiskon / 100;
        double totalBayar = total - potongan;

        System.out.println("Diskon       : " + persenDiskon + "%");
        System.out.println("Potongan     : Rp " + potongan);
        System.out.println("Total bayar  : Rp " + totalBayar);
        input.close();
    }
}
