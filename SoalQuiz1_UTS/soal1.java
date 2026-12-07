package SoalQuiz1_UTS;
/* buat class buku dgn atribut judul,penlus,tahun terbis
buat konstruktor
buat method tampilkaninfo
buat minimal dua objek buku panggil
panggil tampil info masing2*/


import java.util.Scanner;

class Buku {
   
    String judul;
    String penulis;
    int tahunTerbit;

   
    Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

  
    void tampilkanInfo() {
        System.out.println("------------------");
        System.out.println("judul buku   : " + judul);
        System.out.println("penulis      : " + penulis);
        System.out.println("tahun Terbit : " + tahunTerbit);
    }
}

public class soal1 {
    public static void main(String[] args) {
      
        Scanner input = new Scanner(System.in);

        System.out.printf("masukin judul buku 1 : ");
        String judul1 = input.nextLine();
        System.out.printf("masukin penulis buku 1 : ");
        String penulis1 = input.nextLine();
        System.out.printf("masukin tahun terbit 1 : ");
        int tahunTerbit1 = input.nextInt();
        input.nextLine();


        Buku buku1 = new Buku(judul1, penulis1, tahunTerbit1);

        System.out.printf("masukin judul buku 2: ");
        String judul2 = input.nextLine();
        System.out.printf("masukin penulis buku 2 : ");
        String penulis2 = input.nextLine();
        System.out.printf("masukin tahun terbit 2 : ");
        int tahunTerbit2 = input.nextInt();
        input.nextLine();
        
        Buku buku2 = new Buku(judul2, penulis2, tahunTerbit2);




       
        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
input.close();
    }   
    
}
