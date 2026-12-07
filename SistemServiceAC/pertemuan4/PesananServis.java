
public class PesananServis {

    public String kodeServis;
    public String jenisServis;
    public int jumlahAC;
    public double hargaPerUnit;

    // Method dengan parameter untuk menghitung total biaya
    public double hitungTotalBiaya(int jumlahAC, double hargaPerUnit) {
        double totalBiaya = jumlahAC * hargaPerUnit;
        return totalBiaya;
    }

    public void tampilkanData() {
        System.out.println("Kode Servis     : " + kodeServis);
        System.out.println("Jenis Servis    : " + jenisServis);
        System.out.println("Jumlah AC       : " + jumlahAC);
        System.out.println("Harga Per Unit  : Rp" + hargaPerUnit);
        System.out.println("Total Biaya     : Rp" +
            hitungTotalBiaya(jumlahAC, hargaPerUnit));
    }
}
