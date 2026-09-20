package belajar;

public class MateriArrayDanString {
    public static void main(String[] args) {
        String[] namaTeman = {"Dimas", "Rikza", "Juanda"};
        int[] angka = {10, 20, 30, 40};

        System.out.println("Teman pertama: " + namaTeman[0]);
        System.out.println("Jumlah angka: " + angka.length);

        System.out.println("Isi array:");
        for (int angkaSatu : angka) {
            System.out.println(angkaSatu);
        }

        String teks = "Rafi Andiansyah";
        System.out.println("Panjang: " + teks.length());
        System.out.println("Huruf besar: " + teks.toUpperCase());
        System.out.println("Karakter pertama: " + teks.charAt(0));
        System.out.println("Mengandung Rafi: " + teks.contains("Rafi"));
        System.out.println("Sama dengan Rafi: " + teks.equals("Rafi"));
    }
}