
public class Pelanggan {

    // Atribut dibuat private
    private String nama;
    private String alamat;
    private String noHP;

    // Setter untuk mengisi data pelanggan
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    // Getter untuk mengambil data pelanggan
    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoHP() {
        return noHP;
    }

    // Method menampilkan data pelanggan
    public void tampilkanData() {
        System.out.println("Nama       : " + nama);
        System.out.println("Alamat     : " + alamat);
        System.out.println("No. HP     : " + noHP);
    }
}
