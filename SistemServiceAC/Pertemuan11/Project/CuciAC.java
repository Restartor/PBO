public class CuciAC extends LayananAC {

    private static final double TAMBAHAN_OUTDOOR = 25000; // per unit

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

    // Overriding: cuci indoor + outdoor ada biaya tambahan per unit
    @Override
    public double hitungBiaya(int jumlahUnit) {

        double biaya = super.hitungBiaya(jumlahUnit);

        if (cakupanPembersihan != null
                && cakupanPembersihan.toLowerCase().contains("outdoor")) {
            biaya += TAMBAHAN_OUTDOOR * jumlahUnit;
        }

        return biaya;
    }
}
