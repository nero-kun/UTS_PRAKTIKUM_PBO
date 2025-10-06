package Perpustakaan_UTS;

public class Main {
    public static void main(String[] args) {
        Perpustakaan lib = new Perpustakaan();

  
        lib.tambahBuku(new Buku("Pemrograman Java", "Andi"));
        lib.tambahBuku(new Buku("Struktur Data", "Budi"));
        lib.tambahBuku(new Buku("Basis Data", "Citra"));

   
        lib.tambahAnggota(new Anggota("A001", "Nero"));
        lib.tambahAnggota(new Anggota("A002", "Sheva"));

        
        lib.tampilkanDaftarBuku();
        lib.tampilkanDaftarAnggota();

    
        lib.pinjamBuku("A001", "Pemrograman Java");
        lib.pinjamBuku("A002", "Basis Data");

      
        lib.tampilkanTransaksi();

        
        lib.kembalikanBuku("Pemrograman Java");

        
        lib.tampilkanTransaksi();
        lib.tampilkanDaftarBuku();
    }
}
