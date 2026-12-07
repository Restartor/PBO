
public class PerbaikanAC extends LayananAC {

    private String deskripsiKerusakan;

    // Constructor child class
    public PerbaikanAC() {
        super("Perbaikan AC", 200000);
    }

    public void setDeskripsiKerusakan(String deskripsiKerusakan) {
        this.deskripsiKerusakan = deskripsiKerusakan;
    }

    public String getDeskripsiKerusakan() {
        return deskripsiKerusakan;
    }
}
