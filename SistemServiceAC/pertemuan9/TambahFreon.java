
public class TambahFreon extends LayananAC {

    private String jenisFreon;

    // Constructor child class
    public TambahFreon() {
        super("Tambah Freon", 150000);
    }

    public void setJenisFreon(String jenisFreon) {
        this.jenisFreon = jenisFreon;
    }

    public String getJenisFreon() {
        return jenisFreon;
    }
}
