package Manajemen_Hewan_Peliharaan_UTS;

public class Anjing extends Hewan {
    public Anjing(String nama, int umur) {
        super(nama, umur);
    }

    @Override
    public void bersuara() {
        System.out.println(getNama() + " menggonggong: Guk guk!");
    }
}
