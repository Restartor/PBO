package pertemuan10;

public abstract class MetodePembayaran {
	private int jumlah;

	public final void proses(int jumlah) {
		this.jumlah = jumlah;
		prosesPembayaran();
	}

	protected final int getJumlah() {
		return jumlah;
	}

	protected abstract void prosesPembayaran();
}