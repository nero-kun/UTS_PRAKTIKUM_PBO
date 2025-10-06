package Reservasi_Kendaraan_UTS;

public class Kendaraan {
    private String platNomor;
    private String merk;
    private double hargaSewaPerHari;
    private boolean tersedia = true;

    public Kendaraan(String platNomor, String merk, double hargaSewaPerHari) {
        this.platNomor = platNomor;
        this.merk = merk;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getMerk() {
        return merk;
    }

    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    // Polymorphism
    @Override
    public String toString() {
        return platNomor + " - " + merk + " (Rp " + hargaSewaPerHari + "/hari)" 
               + (tersedia ? " [Tersedia]" : " [Disewa]");
    }
}
