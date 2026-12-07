
public class CuciAC extends LayananAC {

    private String cakupanPembersihan;

    // Constructor child class
    public CuciAC() {
        super("Cuci AC", 75000);
    }

    public void setCakupanPembersihan(String cakupanPembersihan) {
        this.cakupanPembersihan = cakupanPembersihan;
    }

    public String getCakupanPembersihan() {
        return cakupanPembersihan;
    }
}
