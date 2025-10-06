package Reservasi_Kendaraan_UTS;

import java.util.ArrayList;
import java.util.List;

public class Reservasi {
    private List<Kendaraan> daftarKendaraan = new ArrayList<>();
    private List<Penyewa> daftarPenyewa = new ArrayList<>();
    private List<TransaksiSewa> daftarTransaksi = new ArrayList<>();

    public void tambahKendaraan(Kendaraan kendaraan) {
        daftarKendaraan.add(kendaraan);
    }

    public void tambahPenyewa(Penyewa penyewa) {
        daftarPenyewa.add(penyewa);
    }

    public void tampilkanKendaraan() {
        System.out.println("=== Daftar Kendaraan ===");
        for (Kendaraan k : daftarKendaraan) {
            System.out.println(k);
        }
    }

    public void tampilkanPenyewa() {
        System.out.println("=== Daftar Penyewa ===");
        for (Penyewa p : daftarPenyewa) {
            System.out.println(p);
        }
    }

    public void tampilkanTransaksi() {
        System.out.println("=== Daftar Transaksi ===");
        for (TransaksiSewa t : daftarTransaksi) {
            System.out.println(t);
        }
    }

    public void sewaKendaraan(String idPenyewa, String platNomor, int lamaHari) {
        Penyewa penyewa = null;
        for (Penyewa p : daftarPenyewa) {
            if (p.getId().equals(idPenyewa)) {
                penyewa = p;
                break;
            }
        }
        if (penyewa == null) {
            System.out.println("Penyewa tidak ditemukan!");
            return;
        }

        for (Kendaraan k : daftarKendaraan) {
            if (k.getPlatNomor().equalsIgnoreCase(platNomor) && k.isTersedia()) {
                TransaksiSewa transaksi = new TransaksiSewa(penyewa, k, lamaHari);
                daftarTransaksi.add(transaksi);
                System.out.println("Kendaraan berhasil disewa: " + k.getMerk());
                return;
            }
        }
        System.out.println("Kendaraan tidak tersedia atau tidak ditemukan!");
    }
}
