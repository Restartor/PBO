public class Apple extends Fruit {
    private String rasa;

    public Apple(String warna, String rasa) {
        super("Apel", warna);
        this.rasa = rasa;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Rasa  : " + rasa);
    }
}
