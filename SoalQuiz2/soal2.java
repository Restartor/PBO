

import java.util.Scanner;

class mahasiswa {
    private String nim;
    private String nama;
    private double nilaitugas;
    private double nilaiuts;
    private double nilaiuas;

    public mahasiswa(String nim, String nama, double nilaitugas,
                     double nilaiuts, double nilaiuas) {
        this.nim = nim;
        this.nama = nama;
        this.nilaitugas = nilaitugas;
        this.nilaiuts = nilaiuts;
        this.nilaiuas = nilaiuas;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getNilaitugas() {
        return nilaitugas;
    }

    public void setNilaitugas(double nilaitugas) {
        this.nilaitugas = nilaitugas;
    }

    public double getNilaiuts() {
        return nilaiuts;
    }

    public void setNilaiuts(double nilaiuts) {
        this.nilaiuts = nilaiuts;
    }

    public double getNilaiuas() {
        return nilaiuas;
    }

    public void setNilaiuas(double nilaiuas) {
        this.nilaiuas = nilaiuas;
    }

    public double hitungNilaiAkhir() {
        return nilaitugas * 0.30 + nilaiuts * 0.30 + nilaiuas * 0.40;
    }

    public String status() {
        if (hitungNilaiAkhir() > 60) {
            return "lulus";
        }
        return "tidak lulus";
    }
}

public class soal2 {
    public static double inputNilai(Scanner input, String pesan) {
        while (true) {
            System.out.print(pesan);
            if (input.hasNextDouble()) {
                double nilai = input.nextDouble();
                input.nextLine();
                if (nilai >= 0 && nilai <= 100) {
                    return nilai;
                }
                System.out.println("nilai harus 0 sampai 100.");
            } else {
                System.out.println("input harus berupa angka.");
                input.nextLine();
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("== masukan data ==");

        System.out.print("nim: ");
        String nim = input.nextLine();
        System.out.print("nama: ");
        String nama = input.nextLine();

        double tugas = inputNilai(input, "nilai tugas: ");
        double uts = inputNilai(input, "nilai uts: ");
        double uas = inputNilai(input, "nilai uas: ");

        mahasiswa data = new mahasiswa(nim, nama, tugas, uts, uas);


        System.out.println("=================");
        System.out.println("\ndata mahasiswa");
        System.out.println("nim: " + data.getNim());
        System.out.println("nama: " + data.getNama());
        System.out.println("nilai tugas: " + data.getNilaitugas());
        System.out.println("nilai uts: " + data.getNilaiuts());
        System.out.println("nilai uas: " + data.getNilaiuas());
        System.out.println("nilai akhir: " + data.hitungNilaiAkhir());
        System.out.println("===================");
        System.out.println("status: " + data.status());

        input.close();
    }
}
