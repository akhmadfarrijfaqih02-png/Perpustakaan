
package backend;

import java.sql.Date;
import java.sql.ResultSet;

public class Peminjaman {

    // 1. Atribut
    private int idpeminjaman;
    private Anggota anggota;
    private Buku buku;
    private Date tanggalpinjam;
    private Date tanggalkembali;

    // 2. Konstruktor default
    public Peminjaman() {
    }

    // 3. Konstruktor dengan parameter
    public Peminjaman(Anggota anggota, Buku buku,
            Date tanggalpinjam, Date tanggalkembali) {
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalpinjam = tanggalpinjam;
        this.tanggalkembali = tanggalkembali;
    }

    // 4. Getter dan Setter ID Peminjaman
    public int getIdPeminjaman() {
        return idpeminjaman;
    }

    public void setIdPeminjaman(int idpeminjaman) {
        this.idpeminjaman = idpeminjaman;
    }

    // 5. Getter dan Setter Anggota
    public Anggota getAnggota() {
        return anggota;
    }

    public void setAnggota(Anggota anggota) {
        this.anggota = anggota;
    }

    // 6. Getter dan Setter Buku
    public Buku getBuku() {
        return buku;
    }

    public void setBuku(Buku buku) {
        this.buku = buku;
    }

    // 7. Getter dan Setter Tanggal Pinjam
    public Date getTanggalpinjam() {
        return tanggalpinjam;
    }

    public void setTanggalpinjam(Date tanggalpinjam) {
        this.tanggalpinjam = tanggalpinjam;
    }

    // 8. Getter dan Setter Tanggal Kembali
    public Date getTanggalkembali() {
        return tanggalkembali;
    }

    public void setTanggalkembali(Date tanggalkembali) {
        this.tanggalkembali = tanggalkembali;
    }

    // 9. Mengambil data peminjaman berdasarkan ID
    public Peminjaman getById(int id) {

        Peminjaman peminjaman = new Peminjaman();

        String sql = "SELECT * FROM peminjaman WHERE idpeminjaman = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            if (rs != null && rs.next()) {

                peminjaman.setIdPeminjaman(
                        rs.getInt("idpeminjaman"));

                peminjaman.setAnggota(
                        new Anggota().getById(rs.getInt("idanggota")));

                peminjaman.setBuku(
                        new Buku().getById(rs.getInt("idbuku")));

                peminjaman.setTanggalpinjam(
                        rs.getDate("tanggalpinjam"));

                peminjaman.setTanggalkembali(
                        rs.getDate("tanggalkembali"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return peminjaman;
    }

    // 10. Mengambil seluruh data peminjaman
    public java.util.ArrayList<Peminjaman> getAll() {

        java.util.ArrayList<Peminjaman> daftar = new java.util.ArrayList<>();

        String sql = "SELECT * FROM peminjaman ORDER BY idpeminjaman";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Peminjaman peminjaman = new Peminjaman();

                peminjaman.setIdPeminjaman(
                        rs.getInt("idpeminjaman"));

                peminjaman.setAnggota(
                        new Anggota().getById(rs.getInt("idanggota")));

                peminjaman.setBuku(
                        new Buku().getById(rs.getInt("idbuku")));

                peminjaman.setTanggalpinjam(
                        rs.getDate("tanggalpinjam"));

                peminjaman.setTanggalkembali(
                        rs.getDate("tanggalkembali"));

                daftar.add(peminjaman);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return daftar;
    }

    // 11. Menyimpan atau memperbarui data peminjaman
    public boolean save() {

        String sql;

        if (this.idpeminjaman == 0) {

            sql = "INSERT INTO peminjaman "
                    + "(idanggota, idbuku, tanggalpinjam, tanggalkembali) "
                    + "VALUES ("
                    + this.anggota.getIdAnggota() + ", "
                    + this.buku.getIdBuku() + ", '"
                    + this.tanggalpinjam + "', '"
                    + this.tanggalkembali + "')";

        } else {

            sql = "UPDATE peminjaman SET "
                    + "idanggota = " + this.anggota.getIdAnggota() + ", "
                    + "idbuku = " + this.buku.getIdBuku() + ", "
                    + "tanggalpinjam = '" + this.tanggalpinjam + "', "
                    + "tanggalkembali = '" + this.tanggalkembali + "' "
                    + "WHERE idpeminjaman = " + this.idpeminjaman;
        }

        return DBHelper.executeQuery(sql);
    }

    // 12. Menghapus data peminjaman
    public boolean delete() {

        String sql = "DELETE FROM peminjaman "
                + "WHERE idpeminjaman = " + this.idpeminjaman;

        return DBHelper.executeQuery(sql);
    }

}
