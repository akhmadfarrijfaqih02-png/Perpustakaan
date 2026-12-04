package backend;

import java.sql.*;

public class DBHelper {
    private static Connection koneksi;

    public static void bukaKoneksi() {
        if (koneksi == null) {
            try {
                String url = "jdbc:mysql://localhost:3306/dbperpus";
                String user = "root";
                String password = "1234";
                Class.forName("com.mysql.cj.jdbc.Driver"); // new version
                koneksi = DriverManager.getConnection(url, user, password);
            } catch (ClassNotFoundException e) {
                System.out.println("Driver MySQL tidak ditemukan!");
                e.printStackTrace();
            } catch (SQLException e) {
                System.out.println("Koneksi ke database gagal!");
                e.printStackTrace();
            }
        }
    }

    public static int insertQueryGetId(String query) {
        bukaKoneksi();
        int num = 0;
        int result = -1;

        try {
            Statement stmt = koneksi.createStatement();
            num = stmt.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);
            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                result = rs.getInt(1);
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
            result = -1;
        }

        return result;
    }

    public static boolean executeQuery(String query) {
        bukaKoneksi();
        boolean result = false;

        try {
            Statement stmt = koneksi.createStatement();
            stmt.executeUpdate(query);

            result = true;

            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public static ResultSet selectQuery(String query) {
        bukaKoneksi();
        ResultSet rs = null;

        try {
            Statement stmt = koneksi.createStatement();
            rs = stmt.executeQuery(query);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return rs;
    }

    public static boolean cekKoneksi() {
        try {
            bukaKoneksi();

            if (koneksi != null && !koneksi.isClosed()) {
                System.out.println("Koneksi database berhasil!");
                return true;
            }

        } catch (SQLException e) {
            System.out.println("Koneksi database gagal!");
            e.printStackTrace();
        }

        return false;
    }

    public static void tampilkanKategori() {
        bukaKoneksi();

        String sql = "SELECT idkategori, nama, keterangan FROM kategori";

        try {
            Statement stmt = koneksi.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n=== DATA KATEGORI ===");

            boolean adaData = false;

            while (rs.next()) {
                adaData = true;

                System.out.println("ID         : " + rs.getInt("idkategori"));
                System.out.println("Nama       : " + rs.getString("nama"));
                System.out.println("Keterangan : " + rs.getString("keterangan"));
                System.out.println("---------------------------");
            }

            if (!adaData) {
                System.out.println("Belum ada data kategori.");
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println("Gagal membaca data kategori!");
            e.printStackTrace();
        }
    }

    public static void tampilkanAnggota() {
        bukaKoneksi();

        String sql = "SELECT idanggota, nama, alamat, telepon FROM anggota";

        try {
            Statement stmt = koneksi.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n=== DATA ANGGOTA ===");

            while (rs.next()) {
                System.out.println("ID       : " + rs.getInt("idanggota"));
                System.out.println("Nama     : " + rs.getString("nama"));
                System.out.println("Alamat   : " + rs.getString("alamat"));
                System.out.println("Telepon  : " + rs.getString("telepon"));
                System.out.println("----------------------");
            }

            rs.close();
            stmt.close();

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan anggota!");
            e.printStackTrace();
        }
    }

    public static void tambahAnggota(String nama, String alamat, String telepon) {
        bukaKoneksi();

        String sql = "INSERT INTO anggota (nama, alamat, telepon) VALUES (?, ?, ?)";

        try {
            PreparedStatement pstmt = koneksi.prepareStatement(sql);

            pstmt.setString(1, nama);
            pstmt.setString(2, alamat);
            pstmt.setString(3, telepon);

            int hasil = pstmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data anggota berhasil ditambahkan!");
            }

            pstmt.close();

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan anggota!");
            e.printStackTrace();
        }
    }

    public static void updateAnggota(int idanggota, String nama,
            String alamat, String telepon) {
        bukaKoneksi();

        String sql = "UPDATE anggota SET nama = ?, alamat = ?, telepon = ? WHERE idanggota = ?";

        try {
            PreparedStatement pstmt = koneksi.prepareStatement(sql);

            pstmt.setString(1, nama);
            pstmt.setString(2, alamat);
            pstmt.setString(3, telepon);
            pstmt.setInt(4, idanggota);

            int hasil = pstmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data anggota berhasil diperbarui!");
            } else {
                System.out.println("Data anggota tidak ditemukan!");
            }

            pstmt.close();

        } catch (SQLException e) {
            System.out.println("Gagal memperbarui anggota!");
            e.printStackTrace();
        }
    }

    public static void hapusAnggota(int idanggota) {
        bukaKoneksi();

        String sql = "DELETE FROM anggota WHERE idanggota = ?";

        try {
            PreparedStatement pstmt = koneksi.prepareStatement(sql);

            pstmt.setInt(1, idanggota);

            int hasil = pstmt.executeUpdate();

            if (hasil > 0) {
                System.out.println("Data anggota berhasil dihapus!");
            } else {
                System.out.println("Data anggota tidak ditemukan!");
            }

            pstmt.close();

        } catch (SQLException e) {
            System.out.println("Gagal menghapus anggota!");
            e.printStackTrace();
        }
    }

}