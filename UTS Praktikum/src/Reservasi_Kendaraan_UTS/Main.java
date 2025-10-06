package Reservasi_Kendaraan_UTS;

public class Main {
    public static void main(String[] args) {
        Reservasi reservasi = new Reservasi();

        // Tambah kendaraan
        reservasi.tambahKendaraan(new Mobil("B1234AA", "Toyota Avanza", 300000, 7));
        reservasi.tambahKendaraan(new Mobil("B5678BB", "Honda Brio", 250000, 5));
        reservasi.tambahKendaraan(new Motor("B9999CC", "Yamaha NMAX", 100000, 155));

        // Tambah penyewa
        reservasi.tambahPenyewa(new Penyewa("P001", "Nero"));
        reservasi.tambahPenyewa(new Penyewa("P002", "Sheva"));

        // Tampilkan data
        reservasi.tampilkanKendaraan();
        reservasi.tampilkanPenyewa();

        // Transaksi sewa
        reservasi.sewaKendaraan("P001", "B1234AA", 3);
        reservasi.sewaKendaraan("P002", "B9999CC", 2);

        // Tampilkan transaksi
        reservasi.tampilkanTransaksi();
    }
}
