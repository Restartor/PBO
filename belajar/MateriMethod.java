package belajar;


public class MateriMethod {
    static int tambah(int angkaPertama, int angkaKedua) {
        return angkaPertama + angkaKedua;
    }

    static int kuadrat(int angka) {
        return angka * angka;
    }

    static void sapa(String nama) {
        System.out.println("Halo " + nama);
    }

    public static void main(String[] args) {
        int hasilTambah = tambah(5, 3);
        int hasilKuadrat = kuadrat(5);

        System.out.println("Hasil tambah: " + hasilTambah);
        System.out.println("Hasil kuadrat: " + hasilKuadrat);
        sapa("Rafi");
    }
}