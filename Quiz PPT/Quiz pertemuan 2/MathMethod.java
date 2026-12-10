public class MathMethod {

    // Method: menghitung sisi miring segitiga siku-siku (Pythagoras)
    static double hitungSisiMiring(double a, double b) {
        return Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
    }

    // Method: menghitung luas lingkaran
    static double hitungLuasLingkaran(double r) {
        return Math.PI * Math.pow(r, 2);
    }

    public static void main(String[] args) {
        // Tipe data
        int sisiA = 3;
        int sisiB = 4;
        double jariJari = 7.5;
        String nama = "Kelompok 1";
        char kode = 'A';
        boolean selesai = true;

        // Pemanggilan method + ekspresi
        double sisiMiring = hitungSisiMiring(sisiA, sisiB);
        double luasLingkaran = hitungLuasLingkaran(jariJari);
        double total = sisiMiring + luasLingkaran;       // ekspresi aritmatika
        boolean besar = total > 100;                      // ekspresi relasional

        System.out.println("Nama          : " + nama);
        System.out.println("Kode          : " + kode);
        System.out.println("Sisi miring   : " + sisiMiring);
        System.out.println("Luas lingkaran: " + luasLingkaran);
        System.out.println("Total         : " + total);
        System.out.println("Total > 100?  : " + besar);
        System.out.println("Selesai       : " + selesai);

        // Beberapa method Math lain
        System.out.println("Math.max(10, 20)  = " + Math.max(10, 20));
        System.out.println("Math.abs(-15)     = " + Math.abs(-15));
        System.out.println("Math.round(4.6)   = " + Math.round(4.6));
    }
}
