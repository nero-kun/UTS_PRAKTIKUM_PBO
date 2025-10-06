package Reservasi_Kendaraan_UTS;

public class TransaksiSewa {
    private Penyewa penyewa;
    private Kendaraan kendaraan;
    private int lamaHari;
    private boolean selesai;

    public TransaksiSewa(Penyewa penyewa, Kendaraan kendaraan, int lamaHari) {
        this.penyewa = penyewa;
        this.kendaraan = kendaraan;
        this.lamaHari = lamaHari;
        this.selesai = false;
        kendaraan.setTersedia(false);
    }

    public double hitungTotalBiaya() {
        return kendaraan.getHargaSewaPerHari() * lamaHari;
    }

    public void selesaiSewa() {
        this.selesai = true;
        kendaraan.setTersedia(true);
    }

    @Override
    public String toString() {
        return "Transaksi: " + penyewa.getNama() + " menyewa " + kendaraan.getMerk() 
                + " selama " + lamaHari + " hari, Total: Rp " + hitungTotalBiaya() 
                + (selesai ? " [Selesai]" : " [Berjalan]");
    }
}
