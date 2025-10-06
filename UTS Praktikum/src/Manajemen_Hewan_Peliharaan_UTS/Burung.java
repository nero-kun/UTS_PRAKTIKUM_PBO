package Manajemen_Hewan_Peliharaan_UTS;

public class Burung extends Hewan {
    public Burung(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void bersuara() {
        System.out.println(getNama() + " berkicau: Cuit cuit!");
    }
}
