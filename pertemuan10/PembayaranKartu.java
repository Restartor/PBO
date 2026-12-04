package pertemuan10;

public class PembayaranKartu extends MetodePembayaran {
	@Override
	protected void prosesPembayaran() {
		System.out.println("Pembayaran dengan kartu: Rp" + getJumlah());
	}
}
