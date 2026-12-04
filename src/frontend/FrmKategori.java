
package frontend;

import backend.Kategori;

import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FrmKategori extends JFrame {

    // Komponen form
    private JTextField txtIdKategori;
    private JTextField txtNama;
    private JTextField txtKeterangan;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnHapus;
    private JButton btnTambahBaru;
    private JButton btnCari;

    private JTable tblKategori;
    private DefaultTableModel model;

    // Konstruktor
    public FrmKategori() {

        setTitle("Aplikasi Perpustakaan - Data Kategori");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Judul
        JLabel lblJudul = new JLabel(
                "MANAJEMEN DATA KATEGORI",
                SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        panelUtama.add(lblJudul, BorderLayout.NORTH);

        // Panel form
        JPanel panelForm = new JPanel(new GridLayout(3, 2, 10, 10));

        txtIdKategori = new JTextField();
        txtIdKategori.setEnabled(false);

        txtNama = new JTextField();
        txtKeterangan = new JTextField();

        panelForm.add(new JLabel("ID Kategori"));
        panelForm.add(txtIdKategori);

        panelForm.add(new JLabel("Nama Kategori"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Keterangan"));
        panelForm.add(txtKeterangan);

        // Panel tombol
        btnSimpan = new JButton("Simpan");
        btnHapus = new JButton("Hapus");
        btnTambahBaru = new JButton("Tambah Baru");

        JPanel panelTombol = new JPanel(new FlowLayout());

        panelTombol.add(btnSimpan);
        panelTombol.add(btnHapus);
        panelTombol.add(btnTambahBaru);

        // Panel pencarian
        txtCari = new JTextField(20);
        btnCari = new JButton("Cari");

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        panelCari.add(new JLabel("Cari Kategori:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);

        // Panel bagian atas
        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));

        JPanel panelInput = new JPanel(new BorderLayout(10, 10));
        panelInput.add(panelForm, BorderLayout.CENTER);
        panelInput.add(panelTombol, BorderLayout.SOUTH);

        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelCari, BorderLayout.SOUTH);

        panelUtama.add(panelAtas, BorderLayout.CENTER);

        // Tabel kategori
        model = new DefaultTableModel(
                new Object[] { "ID", "Nama", "Keterangan" }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblKategori = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tblKategori);

        panelUtama.add(scrollPane, BorderLayout.SOUTH);

        // Mengatur ukuran area tabel
        scrollPane.setPreferredSize(new Dimension(700, 200));

        add(panelUtama);

        // Menjalankan method awal
        kosongkanForm();
        tampilkanData();

        // Event tombol
        btnSimpan.addActionListener(e -> simpanData());
        btnHapus.addActionListener(e -> hapusData());
        btnTambahBaru.addActionListener(e -> kosongkanForm());
        btnCari.addActionListener(e -> cariData());

        // Event klik tabel
        tblKategori.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int baris = tblKategori.getSelectedRow();

                if (baris != -1) {
                    txtIdKategori.setText(
                            model.getValueAt(baris, 0).toString());

                    txtNama.setText(
                            model.getValueAt(baris, 1).toString());

                    txtKeterangan.setText(
                            model.getValueAt(baris, 2).toString());
                }
            }
        });
    }

    // Mengosongkan form
    private void kosongkanForm() {

        txtIdKategori.setText("");
        txtNama.setText("");
        txtKeterangan.setText("");

        tblKategori.clearSelection();
        txtNama.requestFocus();
    }

    // Menampilkan seluruh data kategori
    private void tampilkanData() {

        model.setRowCount(0);

        ArrayList<Kategori> daftarKategori = new Kategori().getAll();

        for (Kategori k : daftarKategori) {

            model.addRow(new Object[] {
                    k.getIdKategori(),
                    k.getNama(),
                    k.getKeterangan()
            });
        }
    }

    // Menyimpan atau memperbarui kategori
    private void simpanData() {

        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nama kategori harus diisi!");
            return;
        }

        Kategori kategori = new Kategori();

        if (!txtIdKategori.getText().isEmpty()) {
            kategori.setIdKategori(
                    Integer.parseInt(txtIdKategori.getText()));
        }

        kategori.setNama(txtNama.getText());
        kategori.setKeterangan(txtKeterangan.getText());

        if (kategori.save()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data kategori berhasil disimpan!");

            kosongkanForm();
            tampilkanData();

        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Data kategori gagal disimpan!");
        }
    }

    // Menghapus kategori
    private void hapusData() {

        if (txtIdKategori.getText().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data kategori yang akan dihapus!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus kategori ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            Kategori kategori = new Kategori();

            kategori.setIdKategori(
                    Integer.parseInt(txtIdKategori.getText()));

            if (kategori.delete()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Data kategori berhasil dihapus!");

                kosongkanForm();
                tampilkanData();
            }
        }
    }

    // Mencari kategori
    private void cariData() {

        model.setRowCount(0);

        ArrayList<Kategori> hasil = new Kategori().search(txtCari.getText());

        for (Kategori k : hasil) {

            model.addRow(new Object[] {
                    k.getIdKategori(),
                    k.getNama(),
                    k.getKeterangan()
            });
        }
    }

    // Main program
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FrmKategori().setVisible(true);
        });
    }
}
