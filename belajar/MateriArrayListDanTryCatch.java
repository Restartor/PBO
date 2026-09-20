package belajar;


import java.util.ArrayList;

public class MateriArrayListDanTryCatch {
    public static void main(String[] args) {
        ArrayList<String> nama = new ArrayList<>();
        nama.add("Rafi");
        nama.add("Dimas");
        nama.remove("Dimas");
        System.out.println("Daftar nama: " + nama);

        try {
            int hasil = 10 / 0;
            System.out.println(hasil);
        } catch (ArithmeticException error) {
            System.out.println("Terjadi error: " + error.getMessage());
        }
    }
}