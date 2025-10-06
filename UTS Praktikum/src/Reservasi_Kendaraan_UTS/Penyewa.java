package Reservasi_Kendaraan_UTS;

public class Penyewa {
    private String id;
    private String nama;

    public Penyewa(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public String toString() {
        return "Penyewa ID: " + id + ", Nama: " + nama;
    }
}
