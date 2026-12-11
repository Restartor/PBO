import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;   // b == 0 -> ArithmeticException
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break;               // berhasil -> keluar loop
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka bulat!");
                sc.nextLine();       // buang input salah, kalau tidak loop tak berujung
            } catch (ArithmeticException e) {
                System.out.println("Pembagi (b) tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
        sc.close();
    }
}
