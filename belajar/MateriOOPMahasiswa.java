package belajar;


class Mahasiswa {
    private final String nama;
    private final int umur;

    Mahasiswa(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    void belajar() {
        System.out.println(nama + " sedang belajar");
    }

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

public class MateriOOPMahasiswa {
    public static void main(String[] args) {
        Mahasiswa mahasiswa = new Mahasiswa("Rafi", 19);
        mahasiswa.tampilkanData();
        mahasiswa.belajar();
    }
}