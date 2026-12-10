public class Programmer extends Employee {
    private double bonusProyek;

    public Programmer(String nama, double gajiPokok, double bonusProyek) {
        super(nama, gajiPokok);
        this.bonusProyek = bonusProyek;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + bonusProyek;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Programmer]");
        super.tampilkanInfo();
    }
}
