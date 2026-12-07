
public class LayananAC {

    private String namaLayanan;
    private double hargaPerUnit;

    // Constructor
    public LayananAC(String namaLayanan, double hargaPerUnit) {
        this.namaLayanan = namaLayanan;
        this.hargaPerUnit = hargaPerUnit;
    }

    // Getter
    public String getNamaLayanan() {
        return namaLayanan;
    }

    public double getHargaPerUnit() {
        return hargaPerUnit;
    }

    // Method parent class
    public void tampilkanInfo() {
        System.out.println("Nama Layanan : " + namaLayanan);
        System.out.println("Harga        : Rp" + hargaPerUnit);
    }
}
