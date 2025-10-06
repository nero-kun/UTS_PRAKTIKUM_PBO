package Manajemen_Hewan_Peliharaan_UTS;

import java.util.ArrayList;
import java.util.List;

public class PetManager {
    private List<Hewan> daftarHewan = new ArrayList<>();

    public void tambahHewan(Hewan hewan) {
        daftarHewan.add(hewan);
        System.out.println(hewan.getNama() + " berhasil ditambahkan!");
    }

    public void tampilkanHewan() {
        System.out.println("=== Daftar Hewan ===");
        if (daftarHewan.isEmpty()) {
            System.out.println("Belum ada hewan yang ditambahkan.");
        } else {
            int i = 1;
            for (Hewan h : daftarHewan) {
                System.out.println(i + ". " + h);
                i++;
            }
        }
    }

    public Hewan pilihHewan(int index) {
        if (index > 0 && index <= daftarHewan.size()) {
            return daftarHewan.get(index - 1);
        } else {
            return null;
        }
    }
}
