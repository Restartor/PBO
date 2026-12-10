public class Designer extends Employee {
    private double tunjanganKreatif;

    public Designer(String nama, double gajiPokok, double tunjanganKreatif) {
        super(nama, gajiPokok);
        this.tunjanganKreatif = tunjanganKreatif;
    }

    @Override
    public double hitungGaji() {
        return gajiPokok + tunjanganKreatif;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Designer]");
        super.tampilkanInfo();
    }
}
