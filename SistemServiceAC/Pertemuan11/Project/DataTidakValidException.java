// Custom checked exception: dipakai untuk semua kesalahan validasi data di project ini
public class DataTidakValidException extends Exception {

    public DataTidakValidException(String pesan) {
        super(pesan);
    }
}
