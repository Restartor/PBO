public class Main {
    public static void main(String[] args) {
        Fruit apel = new Apple("Merah", "Manis");
        Fruit pisang = new Banana("Kuning", 3);
        Fruit jeruk = new Orange("Oranye", true);

        apel.tampilkanInfo();
        System.out.println();
        pisang.tampilkanInfo();
        System.out.println();
        jeruk.tampilkanInfo();
    }
}
