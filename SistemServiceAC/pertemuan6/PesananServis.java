
public class PesananServis {

    // Seluruh atribut menggunakan private
    private String kodeServis;
    private String jenisServis;
    private int jumlahAC;
    private double hargaPerUnit;

    // Setter
    public void setKodeServis(String kodeServis) {
        this.kodeServis = kodeServis;
    }

    public void setJenisServis(String jenisServis) {
        this.jenisServis = jenisServis;
    }

    public void setJumlahAC(int jumlahAC) {
        this.jumlahAC = jumlahAC;
    }

    public void setHargaPerUnit(double hargaPerUnit) {
        this.hargaPerUnit = hargaPerUnit;
    }

    // Getter
    public String getKodeServis() {
        return kodeServis;
    }

    public String getJenisServis() {
        return jenisServis;
    }

    public int getJumlahAC() {
        return jumlahAC;
    }

    public double getHargaPerUnit() {
        return hargaPerUnit;
    }

    // Method menghitung total biaya
    public double hitungTotalBiaya(int jumlahAC, double hargaPerUnit) {
        return jumlahAC * hargaPerUnit;
    }

    // Method menampilkan detail pesanan
    public void tampilkanData() {
        System.out.println("Kode Servis     : " + getKodeServis());
        System.out.println("Jenis Servis    : " + getJenisServis());
        System.out.println("Jumlah AC       : " + getJumlahAC());
        System.out.println("Harga Per Unit  : Rp" + getHargaPerUnit());
        System.out.println("Total Biaya     : Rp" +
            hitungTotalBiaya(getJumlahAC(), getHargaPerUnit()));
    }
}
