package pertemuan10;

import java.util.Scanner;

public class task {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Masukkan jumlah pembayaran: ");
		int jumlah = scanner.nextInt();

		new PembayaranTunai().proses(jumlah);
		new PembayaranKartu().proses(jumlah);
		new PembayaranDigital().proses(jumlah);
		scanner.close();
	}
}
