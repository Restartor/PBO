public class PerbaikanAC extends LayananAC {

    private static final double BIAYA_SURVEI = 50000; // sekali per pesanan

    private String deskripsiKerusakan;

    public PerbaikanAC() {
        super("Perbaikan AC", 200000);
    }

    public void setDeskripsiKerusakan(String deskripsiKerusakan) {
        this.deskripsiKerusakan = deskripsiKerusakan;
    }

    public String getDeskripsiKerusakan() {
        return deskripsiKerusakan;
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {

        super.tampilkanInfo();

        System.out.println(
            "Deskripsi Kerusakan : " + deskripsiKerusakan
        );
    }

    // Overriding: perbaikan ada biaya survei tetap
    @Override
    public double hitungBiaya(int jumlahUnit) {
        return super.hitungBiaya(jumlahUnit) + BIAYA_SURVEI;
    }
}
