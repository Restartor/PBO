package belajar;


public class MateriKonversiDanCasting {
    public static void main(String[] args) {
        double angkaDouble = 10.5;
        int angkaInt = (int) angkaDouble;

        String angkaString = "100";
        int angkaDariString = Integer.parseInt(angkaString);

        String harga = "100.5";
        double hargaDariString = Double.parseDouble(harga);

        System.out.println("Casting double ke int: " + angkaInt);
        System.out.println("String ke int: " + angkaDariString);
        System.out.println("String ke double: " + hargaDariString);
    }
}