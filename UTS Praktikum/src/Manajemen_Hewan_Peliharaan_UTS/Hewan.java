package Manajemen_Hewan_Peliharaan_UTS;

public class Hewan {
    private String nama;
    private int umur;

    public Hewan(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }

    public int getUmur() {
        return umur;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur.");
    }

    // Polymorphism → bisa di-override
    public void bersuara() {
        System.out.println(nama + " mengeluarkan suara.");
    }

    @Override
    public String toString() {
        return nama + " (Umur: " + umur + " tahun)";
    }
}
