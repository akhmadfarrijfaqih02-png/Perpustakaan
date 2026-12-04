
package frontend;

import backend.Buku;
import backend.Kategori;
import java.util.ArrayList;

public class TestBuku {

    public static void main(String[] args) {

        System.out.println("=== TEST BACKEND BUKU ===");

        // 1. Mengambil kategori yang sudah tersedia
        System.out.println("\n1. MENGAMBIL KATEGORI");

        ArrayList<Kategori> daftarKategori = new Kategori().getAll();

        if (daftarKategori.isEmpty()) {
            System.out.println(
                    "Belum ada kategori. Tambahkan kategori terlebih dahulu.");
            return;
        }

        Kategori kategori = daftarKategori.get(0);

        System.out.println("Kategori: " + kategori.getNama());
        System.out.println("ID      : " + kategori.getIdKategori());

        // 2. TEST INSERT
        System.out.println("\n2. TEST INSERT");

        Buku buku1 = new Buku(
                kategori,
                "Buku Percobaan Java",
                "Elex Media",
                "Ahmad");

        if (buku1.save()) {
            System.out.println("Buku berhasil ditambahkan!");
            System.out.println("ID Buku: " + buku1.getIdBuku());
        } else {
            System.out.println("Buku gagal ditambahkan!");
            return;
        }

        // 3. TEST UPDATE
        System.out.println("\n3. TEST UPDATE");

        buku1.setJudul("Buku Percobaan Java Terbaru");

        if (buku1.save()) {
            System.out.println("Buku berhasil diperbarui!");
        } else {
            System.out.println("Buku gagal diperbarui!");
        }

        // 4. TEST SELECT ALL
        System.out.println("\n4. TEST SELECT ALL");

        ArrayList<Buku> daftarBuku = new Buku().getAll();

        for (Buku b : daftarBuku) {
            System.out.println(b);
        }

        // 5. TEST SEARCH
        System.out.println("\n5. TEST SEARCH");

        ArrayList<Buku> hasilCari = new Buku().search("Percobaan");

        for (Buku b : hasilCari) {
            System.out.println(b);
        }

        // 6. TEST SELECT BY ID
        System.out.println("\n6. TEST SELECT BY ID");

        Buku hasil = new Buku().getById(
                buku1.getIdBuku());

        if (hasil != null) {
            System.out.println(hasil);
        } else {
            System.out.println("Buku tidak ditemukan!");
        }

        // 7. TEST DELETE
        System.out.println("\n7. TEST DELETE");

        if (buku1.delete()) {
            System.out.println("Buku berhasil dihapus!");
        } else {
            System.out.println("Buku gagal dihapus!");
        }

        System.out.println("\n=== TEST SELESAI ===");
    }
}
