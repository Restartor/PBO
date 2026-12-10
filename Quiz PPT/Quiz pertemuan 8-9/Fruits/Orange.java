public class Orange extends Fruit {
    private boolean manis;

    public Orange(String warna, boolean manis) {
        super("Jeruk", warna);
        this.manis = manis;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Manis : " + (manis ? "Ya" : "Tidak"));
    }
}
