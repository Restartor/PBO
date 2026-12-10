public class Banana extends Fruit {
    private int jumlahSisir;

    public Banana(String warna, int jumlahSisir) {
        super("Pisang", warna);
        this.jumlahSisir = jumlahSisir;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jumlah sisir : " + jumlahSisir);
    }
}
