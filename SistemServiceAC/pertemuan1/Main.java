public class Main {
    public static void main(String[] args) {

        // Membuat object pelanggan
        Pelanggan pelanggan1 = new Pelanggan();
        Pelanggan pelanggan2 = new Pelanggan();

        // Membuat object pesanan servis
        PesananServis servis1 = new PesananServis();
        PesananServis servis2 = new PesananServis();

        System.out.println("================================");
        System.out.println("   JASA MAINTENANCE AC");
        System.out.println("================================");
        System.out.println("Sistem berhasil dijalankan.");
        System.out.println("Object pelanggan berhasil dibuat.");
        System.out.println("Object pesanan servis berhasil dibuat.");
        System.out.println("================================");

        System.out.println("   DATA PELANGGAN");
        System.out.println("================================");
        System.out.println("Object pelanggan1: " + pelanggan1);
        System.out.println("Object pelanggan2: " + pelanggan2);


        System.out.println("   DATA PESANAN SERVIS");
        System.out.println("================================");
        System.out.println("Object pesanan servis1: " + servis1);
        System.out.println("Object pesanan servis2: " + servis2);

    }
}
