package pertemuan10;

public class PembayaranTunai extends MetodePembayaran {
	@Override
	protected void prosesPembayaran() {
		System.out.println("Pembayaran tunai: Rp" + getJumlah());
	}
}
