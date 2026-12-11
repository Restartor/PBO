public class PesananServis {

    private String kodeServis;
    private int jumlahAC;
    private LayananAC layanan;

    // Setter
    public void setKodeServis(String kodeServis) {
        this.kodeServis = kodeServis;
    }

    public void setJumlahAC(int jumlahAC) throws DataTidakValidException {
        if (jumlahAC <= 0) {
            throw new DataTidakValidException(
                "Jumlah AC harus lebih dari 0."
            );
        }
        this.jumlahAC = jumlahAC;
    }

    public void setLayanan(LayananAC layanan) throws DataTidakValidException {
        if (layanan == null) {
            throw new DataTidakValidException("Layanan tidak boleh kosong.");
        }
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

    // Menghitung total biaya (POLYMORPHISM: hitungBiaya milik objek aslinya yang dipanggil)
    public double hitungTotalBiaya() {

        if (layanan == null) {
            throw new IllegalStateException("Layanan belum dipilih.");
        }

        return layanan.hitungBiaya(jumlahAC);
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
