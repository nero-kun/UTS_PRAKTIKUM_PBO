package Manajemen_Hewan_Peliharaan_UTS;

public class Kucing extends Hewan {
    public Kucing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void bersuara() {
        System.out.println(getNama() + " mengeong: Meong!");
    }
}
