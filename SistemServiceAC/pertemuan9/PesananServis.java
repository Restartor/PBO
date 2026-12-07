
public class PesananServis {

    private String kodeServis;
    private String jenisServis;
    private String detailLayanan;
    private int jumlahAC;
    private double hargaPerUnit;

    // Setter
    public void setKodeServis(String kodeServis) {
        this.kodeServis = kodeServis;
    }

    public void setJenisServis(String jenisServis) {
        this.jenisServis = jenisServis;
    }

    public void setDetailLayanan(String detailLayanan) {
        this.detailLayanan = detailLayanan;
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

    public String getDetailLayanan() {
        return detailLayanan;
    }

    public int getJumlahAC() {
        return jumlahAC;
    }

    public double getHargaPerUnit() {
        return hargaPerUnit;
    }

    // Menghitung total biaya
    public double hitungTotalBiaya(int jumlahAC, double hargaPerUnit) {
        return jumlahAC * hargaPerUnit;
    }

    // Menampilkan detail pesanan
    public void tampilkanData() {

        System.out.println("Kode Servis     : " + getKodeServis());
        System.out.println("Jenis Servis    : " + getJenisServis());
        System.out.println("Detail Layanan  : " + getDetailLayanan());
        System.out.println("Jumlah AC       : " + getJumlahAC());
        System.out.println("Harga Per Unit  : Rp" + getHargaPerUnit());

        System.out.println("Total Biaya     : Rp" +
            hitungTotalBiaya(getJumlahAC(), getHargaPerUnit()));
    }
}
