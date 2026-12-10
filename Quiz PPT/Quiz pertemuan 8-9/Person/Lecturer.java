public class Lecturer extends Person {
    private String nidn;
    private String mataKuliah;

    public Lecturer(String nama, int umur, String nidn, String mataKuliah) {
        super(nama, umur);
        this.nidn = nidn;
        this.mataKuliah = mataKuliah;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Dosen]");
        super.tampilkanInfo();
        System.out.println("NIDN        : " + nidn);
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
}
