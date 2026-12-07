
public class CuciAC extends LayananAC {

    private String cakupanPembersihan;

    public CuciAC() {
        super("Cuci AC", 75000);
    }

    public void setCakupanPembersihan(String cakupanPembersihan) {
        this.cakupanPembersihan = cakupanPembersihan;
    }

    public String getCakupanPembersihan() {
        return cakupanPembersihan;
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {

        super.tampilkanInfo();

        System.out.println(
            "Cakupan Pembersihan : " + cakupanPembersihan
        );
    }
}
