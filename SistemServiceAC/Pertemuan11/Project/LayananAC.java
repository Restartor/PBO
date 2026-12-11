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

    // Method parent class (di-override oleh child class)
    public void tampilkanInfo() {
        System.out.println("Nama Layanan : " + namaLayanan);
        System.out.println("Harga        : Rp" + hargaPerUnit);
    }

    // POLYMORPHISM (overriding): child class boleh mengubah cara hitung biaya
    public double hitungBiaya(int jumlahUnit) {
        return hargaPerUnit * jumlahUnit;
    }

    // POLYMORPHISM (overloading): nama sama, parameter beda
    public double hitungBiaya(int jumlahUnit, double diskonPersen) {
        if (diskonPersen < 0 || diskonPersen > 100) {
            throw new IllegalArgumentException(
                "Diskon harus antara 0 sampai 100 persen."
            );
        }
        // hitungBiaya(int) di bawah ini dipilih saat runtime sesuai tipe objek asli
        double biaya = hitungBiaya(jumlahUnit);
        return biaya - (biaya * diskonPersen / 100);
    }
}
