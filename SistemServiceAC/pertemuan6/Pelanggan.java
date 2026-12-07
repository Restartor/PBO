
public class Pelanggan {

    // Atribut private
    private String nama;
    private String alamat;
    private String noHP;

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoHP() {
        return noHP;
    }

    // Menampilkan data pelanggan
    public void tampilkanData() {
        System.out.println("Nama       : " + getNama());
        System.out.println("Alamat     : " + getAlamat());
        System.out.println("No. HP     : " + getNoHP());
    }
}
