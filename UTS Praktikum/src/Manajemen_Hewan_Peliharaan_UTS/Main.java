package Manajemen_Hewan_Peliharaan_UTS;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PetManager manager = new PetManager();
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== Aplikasi Manajemen Hewan Peliharaan ===");
            System.out.println("1. Tambah Hewan");
            System.out.println("2. Lihat Daftar Hewan");
            System.out.println("3. Pilih Hewan untuk Aksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jenis hewan (kucing/anjing/burung): ");
                    String jenis = sc.nextLine();
                    System.out.print("Masukkan nama hewan: ");
                    String nama = sc.nextLine();
                    System.out.print("Masukkan umur hewan: ");
                    int umur = sc.nextInt();
                    sc.nextLine();

                    Hewan hewan = null;
                    if (jenis.equalsIgnoreCase("kucing")) {
                        hewan = new Kucing(nama, umur);
                    } else if (jenis.equalsIgnoreCase("anjing")) {
                        hewan = new Anjing(nama, umur);
                    } else if (jenis.equalsIgnoreCase("burung")) {
                        hewan = new Burung(nama, umur);
                    } else {
                        System.out.println("Jenis hewan tidak dikenal.");
                    }

                    if (hewan != null) {
                        manager.tambahHewan(hewan);
                    }
                    break;

                case 2:
                    manager.tampilkanHewan();
                    break;

                case 3:
                    manager.tampilkanHewan();
                    System.out.print("Pilih nomor hewan: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    Hewan pilih = manager.pilihHewan(idx);

                    if (pilih != null) {
                        System.out.println("1. Makan\n2. Tidur\n3. Bersuara");
                        System.out.print("Pilih aksi: ");
                        int aksi = sc.nextInt();
                        sc.nextLine();

                        switch (aksi) {
                            case 1 -> pilih.makan();
                            case 2 -> pilih.tidur();
                            case 3 -> pilih.bersuara();
                            default -> System.out.println("Aksi tidak valid!");
                        }
                    } else {
                        System.out.println("Hewan tidak ditemukan!");
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih! Keluar dari aplikasi.");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }

        } while (pilihan != 0);

        sc.close();
    }
}

