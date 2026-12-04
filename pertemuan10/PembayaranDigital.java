package pertemuan10;

public class PembayaranDigital extends MetodePembayaran {
	@Override
	protected void prosesPembayaran() {
		System.out.println("Pembayaran digital: Rp" + getJumlah());
	}
}
