package Reservasi_Kendaraan_UTS;

public class Mobil extends Kendaraan {
    private int jumlahKursi;

    public Mobil(String platNomor, String merk, double hargaSewaPerHari, int jumlahKursi) {
        super(platNomor, merk, hargaSewaPerHari);
        this.jumlahKursi = jumlahKursi;
    }

    @Override
    public String toString() {
        return "Mobil: " + super.toString() + " | Kursi: " + jumlahKursi;
    }
}
