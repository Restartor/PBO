
public class PesananServis {

    private String kodeServis;
    private int jumlahAC;
    private LayananAC layanan;

    // Setter
    public void setKodeServis(String kodeServis) {
        this.kodeServis = kodeServis;
    }

    public void setJumlahAC(int jumlahAC) {
        this.jumlahAC = jumlahAC;
    }

    public void setLayanan(LayananAC layanan) {
        this.layanan = layanan;
    }

    // Getter
    public String getKodeServis() {
        return kodeServis;
    }

    public int getJumlahAC() {
        return jumlahAC;
    }

    public LayananAC getLayanan() {
        return layanan;
    }

    // Menghitung total biaya
    public double hitungTotalBiaya() {

        return jumlahAC * layanan.getHargaPerUnit();
    }

    // Menampilkan detail pesanan
    public void tampilkanData() {

        System.out.println("Kode Servis : " + getKodeServis());

        System.out.println("\n--- INFORMASI LAYANAN ---");

        if (layanan != null) {
            layanan.tampilkanInfo();
        }

        System.out.println("Jumlah AC   : " + getJumlahAC());

        System.out.println(
            "Total Biaya : Rp" + hitungTotalBiaya()
        );
    }
}
