
public class TambahFreon extends LayananAC {

    private String jenisFreon;

    public TambahFreon() {
        super("Tambah Freon", 150000);
    }

    public void setJenisFreon(String jenisFreon) {
        this.jenisFreon = jenisFreon;
    }

    public String getJenisFreon() {
        return jenisFreon;
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {

        super.tampilkanInfo();

        System.out.println("Jenis Freon  : " + jenisFreon);
    }
}
