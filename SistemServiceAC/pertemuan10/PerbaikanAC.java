
public class PerbaikanAC extends LayananAC {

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
}
