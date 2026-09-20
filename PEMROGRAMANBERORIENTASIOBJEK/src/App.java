class Siswa {
    String nama;
    int nilai;

    Siswa(String nama, int nilai) {
        this.nama = nama;
        this.nilai = nilai;
    }

    void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Status: " + (nilai >= 75 ? "Lulus" : "Belum lulus"));
    }
}

public class App {
    public static void main(String[] args) {
        Siswa siswa1 = new Siswa("Andi", 85);
        Siswa siswa2 = new Siswa("Budi", 68);

        System.out.println("=== Data Siswa ===");
        siswa1.tampilkanData();

        System.out.println();
        siswa2.tampilkanData();
    }
}
