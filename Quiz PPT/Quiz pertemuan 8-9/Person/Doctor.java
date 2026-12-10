public class Doctor extends Person {
    private String spesialis;

    public Doctor(String nama, int umur, String spesialis) {
        super(nama, umur);
        this.spesialis = spesialis;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("[Dokter]");
        super.tampilkanInfo();
        System.out.println("Spesialis : " + spesialis);
    }
}
