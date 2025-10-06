package Perpustakaan_UTS;

public class Transaksi {
    private Anggota anggota;
    private Buku buku;
    private boolean statusPengembalian;

    public Transaksi(Anggota anggota, Buku buku) {
        this.anggota = anggota;
        this.buku = buku;
        this.statusPengembalian = false;
    }

    public void kembalikanBuku() {
        this.statusPengembalian = true;
        buku.setTersedia(true);
    }

    @Override
    public String toString() {
        return "Transaksi: " + anggota.getNama() + " meminjam \"" 
                + buku.getJudul() + "\" - " 
                + (statusPengembalian ? "Dikembalikan" : "Belum Dikembalikan");
    }
}
