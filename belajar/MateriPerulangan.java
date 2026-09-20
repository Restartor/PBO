package belajar;


public class MateriPerulangan {
    public static void main(String[] args) {
        System.out.println("For loop:");
        for (int i = 0; i < 5; i++) {
            if (i == 2) {
                continue;
            }
            System.out.println(i);
        }

        System.out.println("While loop:");
        int angka = 0;
        while (angka < 5) {
            System.out.println(angka);
            angka++;
        }

        System.out.println("Do while loop:");
        int hitungan = 0;
        do {
            System.out.println(hitungan);
            hitungan++;
        } while (hitungan < 3);

        System.out.println("Break:");
        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }
    }
}