
public class LayananAC {

    private String namaLayanan;
    private double hargaPerUnit;

    // Setter
    public void setNamaLayanan(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public void setHargaPerUnit(double hargaPerUnit) {
        this.hargaPerUnit = hargaPerUnit;
    }

    // Getter
    public String getNamaLayanan() {
        return namaLayanan;
    }

    public double getHargaPerUnit() {
        return hargaPerUnit;
    }

    // Method informasi layanan
    public void tampilkanInfo() {
        System.out.println("Nama Layanan : " + namaLayanan);
        System.out.println("Harga       : Rp" + hargaPerUnit);
    }
}
