
package frontend;

import backend.Anggota;

import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FrmAnggota extends JFrame {

    // 1. Komponen form
    private JTextField txtIdAnggota;
    private JTextField txtNama;
    private JTextField txtAlamat;
    private JTextField txtTelepon;
    private JTextField txtCari;

    private JButton btnSimpan;
    private JButton btnHapus;
    private JButton btnTambahBaru;
    private JButton btnCari;

    private JTable tblAnggota;
    private DefaultTableModel model;

    // 2. Konstruktor
    public FrmAnggota() {

        setTitle("Aplikasi Perpustakaan - Data Anggota");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama
        JPanel panelUtama = new JPanel(new BorderLayout(10, 10));
        panelUtama.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Judul
        JLabel lblJudul = new JLabel(
                "MANAJEMEN DATA ANGGOTA",
                SwingConstants.CENTER);

        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));

        panelUtama.add(lblJudul, BorderLayout.NORTH);

        // 3. Panel input
        JPanel panelForm = new JPanel(
                new GridLayout(4, 2, 10, 10));

        txtIdAnggota = new JTextField();
        txtIdAnggota.setEnabled(false);

        txtNama = new JTextField();
        txtAlamat = new JTextField();
        txtTelepon = new JTextField();

        panelForm.add(new JLabel("ID Anggota"));
        panelForm.add(txtIdAnggota);

        panelForm.add(new JLabel("Nama Anggota"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Alamat"));
        panelForm.add(txtAlamat);

        panelForm.add(new JLabel("Telepon"));
        panelForm.add(txtTelepon);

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

        panelCari.add(new JLabel("Cari Anggota:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);

        // 6. Menggabungkan panel input dan tombol
        JPanel panelInput = new JPanel(new BorderLayout(10, 10));

        panelInput.add(panelForm, BorderLayout.CENTER);
        panelInput.add(panelTombol, BorderLayout.SOUTH);

        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));

        panelAtas.add(panelInput, BorderLayout.CENTER);
        panelAtas.add(panelCari, BorderLayout.SOUTH);

        panelUtama.add(panelAtas, BorderLayout.CENTER);

        // 7. Membuat tabel anggota
        model = new DefaultTableModel(
                new Object[] {
                        "ID",
                        "Nama",
                        "Alamat",
                        "Telepon"
                }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblAnggota = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(tblAnggota);
        scrollPane.setPreferredSize(new Dimension(750, 200));

        panelUtama.add(scrollPane, BorderLayout.SOUTH);

        add(panelUtama);

        // 8. Menampilkan data awal
        kosongkanForm();
        tampilkanData();

        // 9. Event tombol
        btnSimpan.addActionListener(e -> simpanData());

        btnHapus.addActionListener(e -> hapusData());

        btnTambahBaru.addActionListener(e -> kosongkanForm());

        btnCari.addActionListener(e -> cariData());

        // 10. Event klik tabel
        tblAnggota.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int baris = tblAnggota.getSelectedRow();

                if (baris != -1) {

                    txtIdAnggota.setText(
                            model.getValueAt(baris, 0).toString());

                    txtNama.setText(
                            model.getValueAt(baris, 1).toString());

                    txtAlamat.setText(
                            model.getValueAt(baris, 2).toString());

                    txtTelepon.setText(
                            model.getValueAt(baris, 3).toString());
                }
            }
        });
    }

    // 11. Mengosongkan form
    private void kosongkanForm() {

        txtIdAnggota.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");

        tblAnggota.clearSelection();
        txtNama.requestFocus();
    }

    // 12. Menampilkan seluruh data anggota
    private void tampilkanData() {

        model.setRowCount(0);

        ArrayList<Anggota> daftarAnggota = new Anggota().getAll();

        for (Anggota a : daftarAnggota) {

            model.addRow(new Object[] {
                    a.getIdAnggota(),
                    a.getNama(),
                    a.getAlamat(),
                    a.getTelepon()
            });
        }
    }

    // 13. Menyimpan atau memperbarui data anggota
    private void simpanData() {

        if (txtNama.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nama anggota harus diisi!");
            return;
        }

        if (txtAlamat.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Alamat anggota harus diisi!");
            return;
        }

        if (txtTelepon.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Nomor telepon harus diisi!");
            return;
        }

        Anggota anggota = new Anggota();

        if (!txtIdAnggota.getText().isEmpty()) {

            anggota.setIdAnggota(
                    Integer.parseInt(txtIdAnggota.getText()));
        }

        anggota.setNama(txtNama.getText());
        anggota.setAlamat(txtAlamat.getText());
        anggota.setTelepon(txtTelepon.getText());

        if (anggota.save()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Data anggota berhasil disimpan!");

            kosongkanForm();
            tampilkanData();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Data anggota gagal disimpan!");
        }
    }

    // 14. Menghapus data anggota
    private void hapusData() {

        if (txtIdAnggota.getText().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih data anggota yang akan dihapus!");

            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Apakah kamu yakin ingin menghapus anggota ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            Anggota anggota = new Anggota();

            anggota.setIdAnggota(
                    Integer.parseInt(txtIdAnggota.getText()));

            if (anggota.delete()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Data anggota berhasil dihapus!");

                kosongkanForm();
                tampilkanData();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Data anggota gagal dihapus!");
            }
        }
    }

    // 15. Mencari data anggota
    private void cariData() {

        model.setRowCount(0);

        ArrayList<Anggota> hasil = new Anggota().search(txtCari.getText());

        for (Anggota a : hasil) {

            model.addRow(new Object[] {
                    a.getIdAnggota(),
                    a.getNama(),
                    a.getAlamat(),
                    a.getTelepon()
            });
        }
    }

    // 16. Main program
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new FrmAnggota().setVisible(true);
        });
    }
}
