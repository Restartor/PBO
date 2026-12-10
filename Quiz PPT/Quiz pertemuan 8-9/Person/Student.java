public class Student extends Person {
    private String nim;
    private String jurusan;

    public Student(String nama, int umur, String nim, String jurusan) {
        super(nama, umur);
        this.nim = nim;
        this.jurusan = jurusan;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Mahasiswa]");
        super.tampilkanInfo();
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}
