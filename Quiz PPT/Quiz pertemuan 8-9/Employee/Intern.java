public class Intern extends Employee {
    private int lamaMagang; // dalam bulan

    public Intern(String nama, double gajiPokok, int lamaMagang) {
        super(nama, gajiPokok);
        this.lamaMagang = lamaMagang;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Intern]");
        super.tampilkanInfo();
        System.out.println("Lama Magang: " + lamaMagang + " bulan");
    }
}
