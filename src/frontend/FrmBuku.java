
package frontend;

import backend.*;

import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FrmBuku extends JFrame {

    // 1. Komponen form
    private JTextField txtIdBuku;
    private JComboBox<Kategori> cmbKategori;
    private JTextField txtJudul;
    private JTextField txtPenerbit;
    private JTextField txtPenulis;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnHapus;
    private JButton btnTambahBaru;
    private JButton btnCari;

    private JTable tblBuku;
    private DefaultTableModel model;

    // 2. Konstruktor
    public FrmBuku() {

        setTitle("Aplikasi Perpustakaan - Data Buku");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Judul
        JLabel lblJudul = new JLabel(
                "MANAJEMEN DATA BUKU",
                SwingConstants.CENTER);

        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        panelUtama.add(lblJudul, BorderLayout.NORTH);

        // 3. Panel form
        JPanel panelForm = new JPanel(
                new GridLayout(5, 2, 10, 10));

        txtIdBuku = new JTextField();
        txtIdBuku.setEnabled(false);

        cmbKategori = new JComboBox<>();

        txtJudul = new JTextField();
        txtPenerbit = new JTextField();
        txtPenulis = new JTextField();

        panelForm.add(new JLabel("ID Buku"));
        panelForm.add(txtIdBuku);

        panelForm.add(new JLabel("Kategori"));
        panelForm.add(cmbKategori);

        panelForm.add(new JLabel("Judul Buku"));
        panelForm.add(txtJudul);

        panelForm.add(new JLabel("Penerbit"));
        panelForm.add(txtPenerbit);

        panelForm.add(new JLabel("Penulis"));
        panelForm.add(txtPenulis);

        // 4. Panel tombol
        btnSimpan = new JButton("Simpan");
        btnHapus = new JButton("Hapus");
        btnTambahBaru = new JButton("Tambah Baru");

        JPanel panelTombol = new JPanel(new FlowLayout());

        panelTombol.add(btnSimpan);
        panelTombol.add(btnHapus);
        panelTombol.add(btnTambahBaru);

        // 5. Panel pencarian
        txtCari = new JTextField(20);
        btnCari = new JButton("Cari");

        JPanel panelCari = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        panelCari.add(new JLabel("Cari Buku:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);

        // Menggabungkan panel form
        JPanel panelInput = new JPanel(new BorderLayout(10, 10));

        panelInput.add(panelForm, BorderLayout.CENTER);
        panelInput.add(panelTombol, BorderLayout.SOUTH);

        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));

        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelCari, BorderLayout.SOUTH);

        panelUtama.add(panelAtas, BorderLayout.CENTER);

        // 6. Membuat tabel buku
        model = new DefaultTableModel(
                new Object[] {
                        "ID",
                        "Kategori",
                        "Judul",
                        "Penerbit",
                        "Penulis"
                }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblBuku = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tblBuku);
        scrollPane.setPreferredSize(new Dimension(800, 220));

        panelUtama.add(scrollPane, BorderLayout.SOUTH);

        add(panelUtama);

        // 7. Menampilkan data awal
        kosongkanForm();
        tampilkanCmbKategori();
        tampilkanData();

        // 8. Event tombol
        btnSimpan.addActionListener(e -> simpanData());

        btnHapus.addActionListener(e -> hapusData());

        btnTambahBaru.addActionListener(e -> kosongkanForm());

        btnCari.addActionListener(e -> cariData());

        // 9. Event klik tabel
        tblBuku.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int baris = tblBuku.getSelectedRow();

                if (baris != -1) {

                    txtIdBuku.setText(
                            model.getValueAt(baris, 0).toString());

                    txtJudul.setText(
                            model.getValueAt(baris, 2).toString());

                    txtPenerbit.setText(
                            model.getValueAt(baris, 3).toString());

                    txtPenulis.setText(
                            model.getValueAt(baris, 4).toString());

                    // Memilih kategori berdasarkan ID
                    int idKategori = Integer.parseInt(
                            model.getValueAt(baris, 1).toString());

                    pilihKategori(idKategori);
                }
            }
        });
    }

    // 10. Mengosongkan form
    private void kosongkanForm() {

        txtIdBuku.setText("");
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");

        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }

        tblBuku.clearSelection();
        txtJudul.requestFocus();
    }

    // 11. Menampilkan seluruh data kategori pada ComboBox
    private void tampilkanCmbKategori() {

        DefaultComboBoxModel<Kategori> comboModel = new DefaultComboBoxModel<>();

        ArrayList<Kategori> daftarKategori = new Kategori().getAll();

        for (Kategori k : daftarKategori) {
            comboModel.addElement(k);
        }

        cmbKategori.setModel(comboModel);
    }

    // 12. Memilih kategori berdasarkan ID
    private void pilihKategori(int idKategori) {

        for (int i = 0; i < cmbKategori.getItemCount(); i++) {

            Kategori kategori = cmbKategori.getItemAt(i);

            if (kategori.getIdKategori() == idKategori) {
                cmbKategori.setSelectedIndex(i);
                return;
            }
        }
    }

    // 13. Menampilkan seluruh data buku
    private void tampilkanData() {

        model.setRowCount(0);

        ArrayList<Buku> daftarBuku = new Buku().getAll();

        for (Buku b : daftarBuku) {

            model.addRow(new Object[] {
                    b.getIdBuku(),
                    b.getKategori().getIdKategori(),
                    b.getJudul(),
                    b.getPenerbit(),
                    b.getPenulis()
            });
        }
    }

    // 14. Menyimpan atau memperbarui buku
    private void simpanData() {

        if (cmbKategori.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Silakan pilih kategori buku!");
            return;
        }

        if (txtJudul.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Judul buku harus diisi!");
            return;
        }

        if (txtPenerbit.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Penerbit harus diisi!");
            return;
        }

        if (txtPenulis.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Penulis harus diisi!");
            return;
        }

        Buku buku = new Buku();

        if (!txtIdBuku.getText().isEmpty()) {
            buku.setIdBuku(
                    Integer.parseInt(txtIdBuku.getText()));
        }

        Kategori kategori = (Kategori) cmbKategori.getSelectedItem();

        buku.setKategori(kategori);
        buku.setJudul(txtJudul.getText());
        buku.setPenerbit(txtPenerbit.getText());
        buku.setPenulis(txtPenulis.getText());

        if (buku.save()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data buku berhasil disimpan!");

            kosongkanForm();
            tampilkanData();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Data buku gagal disimpan!");
        }
    }

    // 15. Menghapus data buku
    private void hapusData() {

        if (txtIdBuku.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih buku yang akan dihapus!");

            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus buku ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            Buku buku = new Buku();

            buku.setIdBuku(
                    Integer.parseInt(txtIdBuku.getText()));

            if (buku.delete()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Data buku berhasil dihapus!");

                kosongkanForm();
                tampilkanData();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Data buku gagal dihapus!");
            }
        }
    }

    // 16. Mencari buku
    private void cariData() {

        model.setRowCount(0);

        ArrayList<Buku> hasil = new Buku().search(txtCari.getText());

        for (Buku b : hasil) {

            model.addRow(new Object[] {
                    b.getIdBuku(),
                    b.getKategori().getIdKategori(),
                    b.getJudul(),
                    b.getPenerbit(),
                    b.getPenulis()
            });
        }
    }

    // 17. Main program
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FrmBuku().setVisible(true);
        });
    }
}
