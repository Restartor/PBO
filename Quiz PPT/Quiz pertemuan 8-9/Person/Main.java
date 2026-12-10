public class Main {
    public static void main(String[] args) {
        Person mhs = new Student("Rafi", 20, "20260801211", "Teknik Informatika");
        Person dosen = new Lecturer("Bu Dwi", 40, "0123456789", "Sistem Operasi");
        Person dokter = new Doctor("dr. Ahmad", 35, "Penyakit Dalam");

        mhs.tampilkanInfo();
        System.out.println();
        dosen.tampilkanInfo();
        System.out.println();
        dokter.tampilkanInfo();
    }
}
