
package backend;

import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Kategori {

    // 1. Atribut
    private int idkategori;
    private String nama;
    private String keterangan;

    // 2. Konstruktor default
    public Kategori() {
    }

    // 3. Konstruktor dengan parameter
    public Kategori(String nama, String keterangan) {
        this.nama = nama;
        this.keterangan = keterangan;
    }

    // 4. Getter dan Setter
    public int getIdkategori() {
        return idkategori;
    }

    // Nama alternatif agar sesuai standar penamaan Java
    public int getIdKategori() {
        return idkategori;
    }

    public void setIdkategori(int idkategori) {
        this.idkategori = idkategori;
    }

    public void setIdKategori(int idkategori) {
        this.idkategori = idkategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    // Membantu mengamankan teks saat dimasukkan ke query SQL
    private String escapeSql(String teks) {
        if (teks == null) {
            return "";
        }
        return teks.replace("'", "''");
    }

    // 5. Menyimpan data baru atau memperbarui data
    public boolean save() {

        String sql;

        if (idkategori == 0) {

            // INSERT data kategori baru
            sql = "INSERT INTO kategori (nama, keterangan) VALUES ('"
                    + escapeSql(nama) + "', '"
                    + escapeSql(keterangan) + "')";

            int idBaru = DBHelper.insertQueryGetId(sql);

            if (idBaru > 0) {
                idkategori = idBaru;
                return true;
            }

        } else {

            // UPDATE data kategori
            sql = "UPDATE kategori SET nama = '"
                    + escapeSql(nama) + "', keterangan = '"
                    + escapeSql(keterangan)
                    + "' WHERE idkategori = " + idkategori;

            return DBHelper.executeQuery(sql);
        }

        return false;
    }

    // 6. Menghapus data kategori
    public boolean delete() {

        if (idkategori == 0) {
            return false;
        }

        String sql = "DELETE FROM kategori WHERE idkategori = "
                + idkategori;

        return DBHelper.executeQuery(sql);
    }

    // 7. Mengambil data kategori berdasarkan ID
    public Kategori getById(int id) {

        Kategori kategori = null;

        String sql = "SELECT * FROM kategori WHERE idkategori = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            if (rs != null && rs.next()) {

                kategori = new Kategori();

                kategori.setIdkategori(rs.getInt("idkategori"));
                kategori.setNama(rs.getString("nama"));
                kategori.setKeterangan(rs.getString("keterangan"));
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data kategori!");
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return kategori;
    }

    // 8. Mengambil seluruh data kategori
    public ArrayList<Kategori> getAll() {

        ArrayList<Kategori> daftarKategori = new ArrayList<>();

        String sql = "SELECT * FROM kategori";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Kategori kategori = new Kategori();

                kategori.setIdkategori(rs.getInt("idkategori"));
                kategori.setNama(rs.getString("nama"));
                kategori.setKeterangan(rs.getString("keterangan"));

                daftarKategori.add(kategori);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil seluruh data kategori!");
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return daftarKategori;
    }

    // 9. Mencari kategori berdasarkan nama
    public ArrayList<Kategori> search(String keyword) {

        ArrayList<Kategori> daftarKategori = new ArrayList<>();

        String sql = "SELECT * FROM kategori WHERE nama LIKE '%"
                + escapeSql(keyword) + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Kategori kategori = new Kategori();

                kategori.setIdkategori(rs.getInt("idkategori"));
                kategori.setNama(rs.getString("nama"));
                kategori.setKeterangan(rs.getString("keterangan"));

                daftarKategori.add(kategori);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari data kategori!");
            e.printStackTrace();

        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return daftarKategori;
    }

    // 10. Menampilkan informasi kategori
    @Override
    public String toString() {
        return nama;
    }
}
