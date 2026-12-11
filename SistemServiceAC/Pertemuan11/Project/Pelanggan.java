public class Pelanggan {

    private String nama;
    private String alamat;
    private String noHP;

    // Setter dengan validasi: melempar exception kalau data tidak valid
    public void setNama(String nama) throws DataTidakValidException {
        if (nama == null || nama.trim().isEmpty()) {
            throw new DataTidakValidException("Nama tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public void setAlamat(String alamat) throws DataTidakValidException {
        if (alamat == null || alamat.trim().isEmpty()) {
            throw new DataTidakValidException("Alamat tidak boleh kosong.");
        }
        this.alamat = alamat.trim();
    }

    public void setNoHP(String noHP) throws DataTidakValidException {
        if (noHP == null || !noHP.trim().matches("\\d{9,15}")) {
            throw new DataTidakValidException(
                "Nomor HP harus berupa angka 9-15 digit."
            );
        }
        this.noHP = noHP.trim();
    }

    public String getNama() {
        return nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoHP() {
        return noHP;
    }

    public void tampilkanData() {
        System.out.println("Nama       : " + getNama());
        System.out.println("Alamat     : " + getAlamat());
        System.out.println("No. HP     : " + getNoHP());
    }
}
