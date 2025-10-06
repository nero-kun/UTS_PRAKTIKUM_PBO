package Perpustakaan_UTS;

public class Anggota extends Person {
    private String id;

    public Anggota(String id, String nama) {
        super(nama);
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Anggota ID: " + id + ", Nama: " + getNama();
    }
}
