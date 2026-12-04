
package backend;

import java.util.ArrayList;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Anggota {

    // 1. Atribut
    private int idanggota;
    private String nama;
    private String alamat;
    private String telepon;

    // 2. Konstruktor default
    public Anggota() {
    }

    // 3. Konstruktor dengan parameter
    public Anggota(String nama, String alamat, String telepon) {
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
    }

    // 4. Getter dan Setter
    public int getIdAnggota() {
        return idanggota;
    }

    public void setIdAnggota(int idanggota) {
        this.idanggota = idanggota;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    // 5. Mengamankan teks untuk query SQL
    private String escapeSql(String teks) {
        if (teks == null) {
            return "";
        }
        return teks.replace("'", "''");
    }

    // 6. Menyimpan atau memperbarui data anggota
    public boolean save() {

        String sql;

        if (idanggota == 0) {

            sql = "INSERT INTO anggota (nama, alamat, telepon) VALUES ('"
                    + escapeSql(nama) + "', '"
                    + escapeSql(alamat) + "', '"
                    + escapeSql(telepon) + "')";

            int idBaru = DBHelper.insertQueryGetId(sql);

            if (idBaru > 0) {
                idanggota = idBaru;
                return true;
            }

        } else {

            sql = "UPDATE anggota SET nama = '"
                    + escapeSql(nama) + "', alamat = '"
                    + escapeSql(alamat) + "', telepon = '"
                    + escapeSql(telepon)
                    + "' WHERE idanggota = " + idanggota;

            return DBHelper.executeQuery(sql);
        }

        return false;
    }

    // 7. Menghapus anggota
    public boolean delete() {

        if (idanggota == 0) {
            return false;
        }

        String sql = "DELETE FROM anggota WHERE idanggota = "
                + idanggota;

        return DBHelper.executeQuery(sql);
    }

    // 8. Mengambil anggota berdasarkan ID
    public Anggota getById(int id) {

        Anggota anggota = null;

        String sql = "SELECT * FROM anggota WHERE idanggota = " + id;

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            if (rs != null && rs.next()) {

                anggota = new Anggota();

                anggota.setIdAnggota(rs.getInt("idanggota"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setTelepon(rs.getString("telepon"));
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data anggota!");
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

        return anggota;
    }

    // 9. Mengambil seluruh data anggota
    public ArrayList<Anggota> getAll() {

        ArrayList<Anggota> daftarAnggota = new ArrayList<>();

        String sql = "SELECT * FROM anggota";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Anggota anggota = new Anggota();

                anggota.setIdAnggota(rs.getInt("idanggota"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setTelepon(rs.getString("telepon"));

                daftarAnggota.add(anggota);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil seluruh data anggota!");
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

        return daftarAnggota;
    }

    // 10. Mencari anggota berdasarkan nama
    public ArrayList<Anggota> search(String keyword) {

        ArrayList<Anggota> daftarAnggota = new ArrayList<>();

        String sql = "SELECT * FROM anggota WHERE nama LIKE '%"
                + escapeSql(keyword) + "%'";

        ResultSet rs = DBHelper.selectQuery(sql);

        try {
            while (rs != null && rs.next()) {

                Anggota anggota = new Anggota();

                anggota.setIdAnggota(rs.getInt("idanggota"));
                anggota.setNama(rs.getString("nama"));
                anggota.setAlamat(rs.getString("alamat"));
                anggota.setTelepon(rs.getString("telepon"));

                daftarAnggota.add(anggota);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari data anggota!");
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

        return daftarAnggota;
    }

    // 11. Menampilkan informasi anggota
    @Override
    public String toString() {
        return "Anggota{" +
                "idanggota=" + idanggota +
                ", nama='" + nama + '\'' +
                ", alamat='" + alamat + '\'' +
                ", telepon='" + telepon + '\'' +
                '}';
    }
}
