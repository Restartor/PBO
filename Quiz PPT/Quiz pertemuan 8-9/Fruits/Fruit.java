public class Fruit {
    protected String nama;
    protected String warna;

    public Fruit(String nama, String warna) {
        this.nama = nama;
        this.warna = warna;
    }

    public void tampilkanInfo() {
        System.out.println("Buah  : " + nama);
        System.out.println("Warna : " + warna);
    }
}
