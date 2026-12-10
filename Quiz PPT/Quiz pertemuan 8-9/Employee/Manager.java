public class Manager extends Employee {
    private double tunjanganJabatan;

    public Manager(String nama, double gajiPokok, double tunjanganJabatan) {
        super(nama, gajiPokok);
        this.tunjanganJabatan = tunjanganJabatan;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjanganJabatan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Manager]");
        super.tampilkanInfo();
    }
}
