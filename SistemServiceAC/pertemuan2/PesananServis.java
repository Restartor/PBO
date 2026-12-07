
public class PesananServis {

    // Data pesanan servis
    public String kodeServis;
    public String jenisServis;
    public int jumlahAC;
    public double hargaPerUnit;

    // Method untuk menghitung biaya servis
    public double hitungTotalBiaya() {
        double totalBiaya = jumlahAC * hargaPerUnit;
        return totalBiaya;
    }

    // Method untuk menampilkan data servis
    public void tampilkanData() {
        System.out.println("Kode Servis     : " + kodeServis);
        System.out.println("Jenis Servis    : " + jenisServis);
        System.out.println("Jumlah AC       : " + jumlahAC);
        System.out.println("Harga Per Unit  : Rp" + hargaPerUnit);
        System.out.println("Total Biaya     : Rp" + hitungTotalBiaya());
    }
}
