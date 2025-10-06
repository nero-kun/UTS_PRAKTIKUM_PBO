package Reservasi_Kendaraan_UTS;

public class Motor extends Kendaraan {
    private int kapasitasCC;

    public Motor(String platNomor, String merk, double hargaSewaPerHari, int kapasitasCC) {
        super(platNomor, merk, hargaSewaPerHari);
        this.kapasitasCC = kapasitasCC;
    }

    @Override
    public String toString() {
        return "Motor: " + super.toString() + " | " + kapasitasCC + "cc";
    }
}
