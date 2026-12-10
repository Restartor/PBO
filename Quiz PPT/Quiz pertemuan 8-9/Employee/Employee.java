public class Employee {
    protected String nama;
    protected double gajiPokok;

    public Employee(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    public double hitungGaji() {
        return gajiPokok;
    }

    public void tampilkanInfo() {
        System.out.println("Nama       : " + nama);
        System.out.printf("Gaji Pokok : Rp %,.0f%n", gajiPokok);
        System.out.printf("Total Gaji : Rp %,.0f%n", hitungGaji());
    }
}
