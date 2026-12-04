
package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;

public class FrmPeminjaman extends JFrame {

    // 1. Komponen form
    private JTextField txtIdPeminjaman;
    private JTextField txtIdAnggota;
    private JTextField txtIdBuku;
    private JTextField txtTanggalPinjam;
    private JTextField txtTanggalKembali;

    private JLabel lblNamaAnggota;
    private JLabel lblJudulBuku;

    private JButton btnCariAnggota;
    private JButton btnCariBuku;
    private JButton btnSimpan;
    private JButton btnTambahBaru;
    private JButton btnHapus;

    private JTable tblPeminjaman;
    private DefaultTableModel model;

    // Menyimpan objek anggota dan buku yang ditemukan
    private Anggota anggotaTerpilih;
    private Buku bukuTerpilih;

    // Format tanggal
    private final SimpleDateFormat formatTanggal = new SimpleDateFormat("yyyy/MM/dd");

    // 2. Konstruktor
    public FrmPeminjaman() {

        setTitle("Aplikasi Perpustakaan - Data Peminjaman");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));

        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Judul
        JLabel lblJudul = new JLabel(
                "MANAJEMEN PEMINJAMAN BUKU",
                SwingConstants.CENTER);

        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        // 3. Panel form
        JPanel panelForm = new JPanel(
                new GridLayout(5, 3, 10, 10));

        txtIdPeminjaman = new JTextField();
        txtIdPeminjaman.setEnabled(false);

        txtIdAnggota = new JTextField();
        txtIdBuku = new JTextField();

        txtTanggalPinjam = new JTextField();
        txtTanggalKembali = new JTextField();

        lblNamaAnggota = new JLabel("Nama Anggota");
        lblJudulBuku = new JLabel("Judul Buku");

        btnCariAnggota = new JButton("Cari");
        btnCariBuku = new JButton("Cari");

        panelForm.add(new JLabel("ID Peminjaman"));
        panelForm.add(txtIdPeminjaman);
        panelForm.add(new JLabel(""));

        panelForm.add(new JLabel("ID Anggota"));
        panelForm.add(txtIdAnggota);
        JPanel panelCariAnggota = new JPanel(new BorderLayout(5, 0));
        panelCariAnggota.add(btnCariAnggota, BorderLayout.WEST);
        panelCariAnggota.add(lblNamaAnggota, BorderLayout.CENTER);
        panelForm.add(panelCariAnggota);

        panelForm.add(new JLabel("ID Buku"));
        panelForm.add(txtIdBuku);
        JPanel panelCariBuku = new JPanel(new BorderLayout(5, 0));
        panelCariBuku.add(btnCariBuku, BorderLayout.WEST);
        panelCariBuku.add(lblJudulBuku, BorderLayout.CENTER);
        panelForm.add(panelCariBuku);

        panelForm.add(new JLabel("Tanggal Pinjam"));
        panelForm.add(txtTanggalPinjam);
        panelForm.add(new JLabel("Format: YYYY/MM/DD"));

        panelForm.add(new JLabel("Tanggal Kembali"));
        panelForm.add(txtTanggalKembali);
        panelForm.add(new JLabel("Format: YYYY/MM/DD"));

        // 4. Panel tombol
        btnSimpan = new JButton("Simpan");
        btnTambahBaru = new JButton("Tambah Baru");
        btnHapus = new JButton("Hapus");

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));

        panelTombol.add(btnSimpan);
        panelTombol.add(btnTambahBaru);
        panelTombol.add(btnHapus);

        // 5. Panel bagian atas
        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));

        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        JPanel panelKonten = new JPanel(new BorderLayout(10, 10));

        panelKonten.add(lblJudul, BorderLayout.NORTH);
        panelKonten.add(panelAtas, BorderLayout.CENTER);

        panelUtama.add(panelKonten, BorderLayout.NORTH);

        // 6. Membuat tabel peminjaman
        model = new DefaultTableModel(
                new Object[] {
                        "ID",
                        "ID Anggota",
                        "Nama Anggota",
                        "ID Buku",
                        "Judul Buku",
                        "Tanggal Pinjam",
                        "Tanggal Kembali"
                }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblPeminjaman = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tblPeminjaman);

        panelUtama.add(scrollPane, BorderLayout.CENTER);

        add(panelUtama);

        // 7. Menampilkan data awal
        kosongkanForm();
        tampilkanData();

        // 8. Event tombol
        btnCariAnggota.addActionListener(e -> cariAnggota());
        btnCariBuku.addActionListener(e -> cariBuku());
        btnSimpan.addActionListener(e -> simpanData());
        btnTambahBaru.addActionListener(e -> kosongkanForm());
        btnHapus.addActionListener(e -> hapusData());

        // 9. Event klik tabel
        tblPeminjaman.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int baris = tblPeminjaman.getSelectedRow();

                if (baris != -1) {
                    pilihDataTabel(baris);
                }
            }
        });
    }

    // 10. Mengosongkan form
    private void kosongkanForm() {

        txtIdPeminjaman.setText("");
        txtIdAnggota.setText("");
        txtIdBuku.setText("");
        txtTanggalPinjam.setText("");
        txtTanggalKembali.setText("");

        lblNamaAnggota.setText("Nama Anggota");
        lblJudulBuku.setText("Judul Buku");

        anggotaTerpilih = null;
        bukuTerpilih = null;

        tblPeminjaman.clearSelection();
    }

    // 11. Mencari anggota berdasarkan ID
    private void cariAnggota() {

        try {
            int id = Integer.parseInt(txtIdAnggota.getText().trim());

            anggotaTerpilih = new Anggota().getById(id);

            if (anggotaTerpilih != null
                    && anggotaTerpilih.getIdAnggota() != 0) {

                lblNamaAnggota.setText(
                        anggotaTerpilih.getNama());

            } else {

                anggotaTerpilih = null;
                lblNamaAnggota.setText("Tidak ditemukan");

                JOptionPane.showMessageDialog(
                        this,
                        "Anggota dengan ID tersebut tidak ditemukan!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan ID anggota berupa angka!");
        }
    }

    // 12. Mencari buku berdasarkan ID
    private void cariBuku() {

        try {
            int id = Integer.parseInt(txtIdBuku.getText().trim());

            bukuTerpilih = new Buku().getById(id);

            if (bukuTerpilih != null
                    && bukuTerpilih.getIdBuku() != 0) {

                lblJudulBuku.setText(
                        bukuTerpilih.getJudul());

            } else {

                bukuTerpilih = null;
                lblJudulBuku.setText("Tidak ditemukan");

                JOptionPane.showMessageDialog(
                        this,
                        "Buku dengan ID tersebut tidak ditemukan!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan ID buku berupa angka!");
        }
    }

    // 13. Mengubah teks tanggal menjadi java.sql.Date
    private java.sql.Date ubahTanggal(String tanggal)
            throws Exception {

        formatTanggal.setLenient(false);

        java.util.Date hasil = formatTanggal.parse(tanggal);

        return new java.sql.Date(hasil.getTime());
    }

    // 14. Mengubah tanggal database menjadi teks
    private String tampilkanTanggal(java.sql.Date tanggal) {

        if (tanggal == null) {
            return "";
        }

        return formatTanggal.format(tanggal);
    }

    // 15. Menampilkan seluruh data peminjaman
    private void tampilkanData() {

        model.setRowCount(0);

        ArrayList<Peminjaman> daftar = new Peminjaman().getAll();

        for (Peminjaman p : daftar) {

            model.addRow(new Object[] {
                    p.getIdPeminjaman(),
                    p.getAnggota() == null ? "" : p.getAnggota().getIdAnggota(),
                    p.getAnggota() == null ? "" : p.getAnggota().getNama(),
                    p.getBuku() == null ? "" : p.getBuku().getIdBuku(),
                    p.getBuku() == null ? "" : p.getBuku().getJudul(),
                    tampilkanTanggal(p.getTanggalpinjam()),
                    tampilkanTanggal(p.getTanggalkembali())
            });
        }
    }

    // 16. Memilih data dari tabel
    private void pilihDataTabel(int baris) {

        txtIdPeminjaman.setText(
                model.getValueAt(baris, 0).toString());

        txtIdAnggota.setText(
                model.getValueAt(baris, 1).toString());

        txtIdBuku.setText(
                model.getValueAt(baris, 3).toString());

        txtTanggalPinjam.setText(
                model.getValueAt(baris, 5).toString());

        txtTanggalKembali.setText(
                model.getValueAt(baris, 6).toString());

        cariAnggota();
        cariBuku();
    }

    // 17. Menyimpan atau memperbarui transaksi
    private void simpanData() {

        if (anggotaTerpilih == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan cari dan pilih anggota terlebih dahulu!");
            return;
        }

        if (bukuTerpilih == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan cari dan pilih buku terlebih dahulu!");
            return;
        }

        try {

            java.sql.Date tanggalPinjam = ubahTanggal(txtTanggalPinjam.getText().trim());

            java.sql.Date tanggalKembali = ubahTanggal(txtTanggalKembali.getText().trim());

            if (tanggalKembali.before(tanggalPinjam)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Tanggal kembali tidak boleh sebelum tanggal pinjam!");
                return;
            }

            Peminjaman peminjaman = new Peminjaman();

            if (!txtIdPeminjaman.getText().isEmpty()) {
                peminjaman.setIdPeminjaman(
                        Integer.parseInt(txtIdPeminjaman.getText()));
            }

            peminjaman.setAnggota(anggotaTerpilih);
            peminjaman.setBuku(bukuTerpilih);
            peminjaman.setTanggalpinjam(tanggalPinjam);
            peminjaman.setTanggalkembali(tanggalKembali);

            if (peminjaman.save()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi peminjaman berhasil disimpan!");

                kosongkanForm();
                tampilkanData();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi gagal disimpan!");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Format tanggal salah. Gunakan YYYY/MM/DD.");
        }
    }

    // 18. Menghapus transaksi
    private void hapusData() {

        if (txtIdPeminjaman.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih transaksi yang akan dihapus!");

            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus transaksi ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            Peminjaman peminjaman = new Peminjaman();

            peminjaman.setIdPeminjaman(
                    Integer.parseInt(txtIdPeminjaman.getText()));

            if (peminjaman.delete()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi berhasil dihapus!");

                kosongkanForm();
                tampilkanData();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Transaksi gagal dihapus!");
            }
        }
    }

    // 19. Main program
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FrmPeminjaman().setVisible(true);
        });
    }
}
