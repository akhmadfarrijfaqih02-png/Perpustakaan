
package backend;

import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Buku {

    // 1. Atribut
    private int idbuku;
    private Kategori kategori;
    private String judul;
    private String penerbit;
    private String penulis;

    // 2. Konstruktor default
    public Buku() {
    }

    // 3. Konstruktor dengan parameter
    public Buku(Kategori kategori, String judul,
            String penerbit, String penulis) {

        this.kategori = kategori;
        this.judul = judul;
        this.penerbit = penerbit;
        this.penulis = penulis;
    }

    // 4. Getter dan Setter
    public int getIdBuku() {
        return idbuku;
    }

    public void setIdBuku(int idbuku) {
        this.idbuku = idbuku;
    }

    public Kategori getKategori() {
        return kategori;
    }

    public void setKategori(Kategori kategori) {
        this.kategori = kategori;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    // 5. Mengamankan teks untuk query SQL
    private String escapeSql(String teks) {
        if (teks == null) {
            return "";
        }
        return teks.replace("'", "''");
    }

    // 6. Menyimpan atau memperbarui data buku
    public boolean save() {

        if (kategori == null || kategori.getIdKategori() <= 0) {
            System.out.println("Kategori buku belum dipilih!");
            return false;
        }

        String sql;

        if (idbuku == 0) {

            sql = "INSERT INTO buku "
                    + "(idkategori, judul, penerbit, penulis) VALUES ("
                    + kategori.getIdKategori() + ", '"
                    + escapeSql(judul) + "', '"
                    + escapeSql(penerbit) + "', '"
                    + escapeSql(penulis) + "')";

            int idBaru = DBHelper.insertQueryGetId(sql);

            if (idBaru > 0) {
                idbuku = idBaru;
                return true;
            }

        } else {

            sql = "UPDATE buku SET "
                    + "idkategori = " + kategori.getIdKategori() + ", "
                    + "judul = '" + escapeSql(judul) + "', "
                    + "penerbit = '" + escapeSql(penerbit) + "', "
                    + "penulis = '" + escapeSql(penulis) + "' "
                    + "WHERE idbuku = " + idbuku;

            return DBHelper.executeQuery(sql);
        }

        return false;
    }

    // 7. Menghapus data buku
    public boolean delete() {

        if (idbuku == 0) {
            return false;
        }

        String sql = "DELETE FROM buku WHERE idbuku = " + idbuku;

        return DBHelper.executeQuery(sql);
    }

    // 8. Mengambil data buku berdasarkan ID
    public Buku getById(int id) {

        Buku buku = null;

        String sql = "SELECT b.idbuku, b.judul, b.penerbit, b.penulis, "
                + "k.idkategori, k.nama, k.keterangan "
                + "FROM buku b "
                + "JOIN kategori k ON b.idkategori = k.idkategori "
                + "WHERE b.idbuku = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            if (rs != null && rs.next()) {

                buku = new Buku();

                buku.setIdBuku(rs.getInt("idbuku"));
                buku.setJudul(rs.getString("judul"));
                buku.setPenerbit(rs.getString("penerbit"));
                buku.setPenulis(rs.getString("penulis"));

                Kategori kat = new Kategori();
                kat.setIdKategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                buku.setKategori(kat);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data buku!");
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

        return buku;
    }

    // 9. Mengambil seluruh data buku
    public ArrayList<Buku> getAll() {

        ArrayList<Buku> daftarBuku = new ArrayList<>();

        String sql = "SELECT b.idbuku, b.judul, b.penerbit, b.penulis, "
                + "k.idkategori, k.nama, k.keterangan "
                + "FROM buku b "
                + "JOIN kategori k ON b.idkategori = k.idkategori";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Buku buku = new Buku();

                buku.setIdBuku(rs.getInt("idbuku"));
                buku.setJudul(rs.getString("judul"));
                buku.setPenerbit(rs.getString("penerbit"));
                buku.setPenulis(rs.getString("penulis"));

                Kategori kat = new Kategori();
                kat.setIdKategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                buku.setKategori(kat);

                daftarBuku.add(buku);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil seluruh data buku!");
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

        return daftarBuku;
    }

    // 10. Mencari buku berdasarkan judul atau penulis
    public ArrayList<Buku> search(String keyword) {

        ArrayList<Buku> daftarBuku = new ArrayList<>();

        String kata = escapeSql(keyword);

        String sql = "SELECT b.idbuku, b.judul, b.penerbit, b.penulis, "
                + "k.idkategori, k.nama, k.keterangan "
                + "FROM buku b "
                + "JOIN kategori k ON b.idkategori = k.idkategori "
                + "WHERE b.judul LIKE '%" + kata + "%' "
                + "OR b.penulis LIKE '%" + kata + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Buku buku = new Buku();

                buku.setIdBuku(rs.getInt("idbuku"));
                buku.setJudul(rs.getString("judul"));
                buku.setPenerbit(rs.getString("penerbit"));
                buku.setPenulis(rs.getString("penulis"));

                Kategori kat = new Kategori();
                kat.setIdKategori(rs.getInt("idkategori"));
                kat.setNama(rs.getString("nama"));
                kat.setKeterangan(rs.getString("keterangan"));

                buku.setKategori(kat);

                daftarBuku.add(buku);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari data buku!");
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

        return daftarBuku;
    }

    // 11. Menampilkan informasi buku
    @Override
    public String toString() {
        return "Buku{" +
                "idbuku=" + idbuku +
                ", kategori=" + kategori +
                ", judul='" + judul + '\'' +
                ", penerbit='" + penerbit + '\'' +
                ", penulis='" + penulis + '\'' +
                '}';
    }
}
