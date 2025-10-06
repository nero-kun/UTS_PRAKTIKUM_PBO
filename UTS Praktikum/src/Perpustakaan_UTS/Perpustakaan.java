package Perpustakaan_UTS;

import java.util.ArrayList;
import java.util.List;

public class Perpustakaan {
    private List<Buku> daftarBuku = new ArrayList<>();
    private List<Anggota> daftarAnggota = new ArrayList<>();
    private List<Transaksi> daftarTransaksi = new ArrayList<>();

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }

    public void tambahAnggota(Anggota anggota) {
        daftarAnggota.add(anggota);
    }

    public void pinjamBuku(String idAnggota, String judulBuku) {
        Anggota anggota = null;
        for (Anggota a : daftarAnggota) {
            if (a.getId().equals(idAnggota)) {
                anggota = a;
                break;
            }
        }

        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan!");
            return;
        }

        for (Buku b : daftarBuku) {
            if (b.getJudul().equalsIgnoreCase(judulBuku) && b.isTersedia()) {
                b.setTersedia(false);
                Transaksi t = new Transaksi(anggota, b);
                daftarTransaksi.add(t);
                System.out.println("Buku berhasil dipinjam: " + b.getJudul());
                return;
            }
        }
        System.out.println("Buku tidak tersedia atau tidak ditemukan!");
    }

    public void kembalikanBuku(String judulBuku) {
        for (Transaksi t : daftarTransaksi) {
            if (t.toString().contains(judulBuku) && !t.toString().contains("Dikembalikan")) {
                t.kembalikanBuku();
                System.out.println("Buku berhasil dikembalikan: " + judulBuku);
                return;
            }
        }
        System.out.println("Transaksi tidak ditemukan!");
    }

    public void tampilkanDaftarBuku() {
        System.out.println("=== Daftar Buku ===");
        for (Buku b : daftarBuku) {
            System.out.println(b);
        }
    }

    public void tampilkanDaftarAnggota() {
        System.out.println("=== Daftar Anggota ===");
        for (Anggota a : daftarAnggota) {
            System.out.println(a);
        }
    }

    public void tampilkanTransaksi() {
        System.out.println("=== Daftar Transaksi ===");
        for (Transaksi t : daftarTransaksi) {
            System.out.println(t);
        }
    }
}
