
package frontend;

import backend.Kategori;
import java.util.ArrayList;

public class TestBackend {

    public static void main(String[] args) {

        System.out.println("=== TEST BACKEND KATEGORI ===");

        // 1. TEST INSERT
        System.out.println("\n1. TEST INSERT");

        Kategori kat1 = new Kategori(
                "Novel",
                "Koleksi buku novel");

        if (kat1.save()) {
            System.out.println("Kategori berhasil ditambahkan!");
            System.out.println("ID kategori: " + kat1.getIdKategori());
        } else {
            System.out.println("Kategori gagal ditambahkan!");
        }

        // 2. TEST UPDATE
        System.out.println("\n2. TEST UPDATE");

        kat1.setKeterangan("Koleksi buku novel dan cerita");

        if (kat1.save()) {
            System.out.println("Kategori berhasil diperbarui!");
        } else {
            System.out.println("Kategori gagal diperbarui!");
        }

        // 3. TEST SELECT ALL
        System.out.println("\n3. TEST SELECT ALL");

        ArrayList<Kategori> daftar = new Kategori().getAll();

        for (Kategori k : daftar) {
            System.out.println(k);
        }

        // 4. TEST SEARCH
        System.out.println("\n4. TEST SEARCH");

        ArrayList<Kategori> hasilCari = new Kategori().search("Novel");

        for (Kategori k : hasilCari) {
            System.out.println(k);
        }

        // 5. TEST SELECT BY ID
        System.out.println("\n5. TEST SELECT BY ID");

        Kategori hasil = new Kategori().getById(
                kat1.getIdKategori());

        if (hasil != null) {
            System.out.println(hasil);
        } else {
            System.out.println("Kategori tidak ditemukan!");
        }

        // 6. TEST DELETE
        System.out.println("\n6. TEST DELETE");

        if (kat1.delete()) {
            System.out.println("Kategori berhasil dihapus!");
        } else {
            System.out.println("Kategori gagal dihapus!");
        }

        System.out.println("\n=== TEST SELESAI ===");
    }
}
