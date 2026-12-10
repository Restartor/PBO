public class Main {
    public static void main(String[] args) {
        Employee m = new Manager("Budi", 10000000, 3000000);
        Employee p = new Programmer("Sinta", 8000000, 2000000);
        Employee d = new Designer("Rina", 7000000, 1000000);
        Employee i = new Intern("Andi", 2000000, 6);

        m.tampilkanInfo();
        System.out.println();
        p.tampilkanInfo();
        System.out.println();
        d.tampilkanInfo();
        System.out.println();
        i.tampilkanInfo();
    }
}
