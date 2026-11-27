package Quis_pertemuan_8;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrameDataBuku extends JFrame {

    private JTextField txtKode, txtJudul, txtPengarang, txtTahun;
    private JComboBox<String> cmbKategori;
    private JButton btnSimpan, btnEdit, btnHapus, btnReset;
    private JTable tabelBuku;
    private DefaultTableModel model;

    public FrameDataBuku() {
        setTitle("Data Buku");
        setSize(650, 520);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(255, 250, 240));

        JLabel lblJudul = new JLabel("DATA BUKU", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        lblJudul.setBounds(20, 15, 600, 30);
        add(lblJudul);

        JLabel lblKode = new JLabel("Kode Buku");
        lblKode.setBounds(30, 65, 100, 25);
        add(lblKode);
        txtKode = new JTextField();
        txtKode.setBounds(140, 65, 180, 25);
        add(txtKode);

        JLabel lblJudulBuku = new JLabel("Judul Buku");
        lblJudulBuku.setBounds(30, 100, 100, 25);
        add(lblJudulBuku);
        txtJudul = new JTextField();
        txtJudul.setBounds(140, 100, 180, 25);
        add(txtJudul);

        JLabel lblPengarang = new JLabel("Pengarang");
        lblPengarang.setBounds(30, 135, 100, 25);
        add(lblPengarang);
        txtPengarang = new JTextField();
        txtPengarang.setBounds(140, 135, 180, 25);
        add(txtPengarang);

        JLabel lblKategori = new JLabel("Kategori");
        lblKategori.setBounds(350, 65, 100, 25);
        add(lblKategori);
        cmbKategori = new JComboBox<>(new String[] {"Novel", "Komik", "Pelajaran", "Sains"});
        cmbKategori.setBounds(440, 65, 160, 25);
        add(cmbKategori);

        JLabel lblTahun = new JLabel("Tahun Terbit");
        lblTahun.setBounds(350, 100, 100, 25);
        add(lblTahun);
        txtTahun = new JTextField();
        txtTahun.setBounds(440, 100, 160, 25);
        add(txtTahun);

        btnSimpan = new JButton("Simpan");
        btnSimpan.setBounds(80, 185, 100, 30);
        add(btnSimpan);

        btnEdit = new JButton("Edit");
        btnEdit.setBounds(200, 185, 100, 30);
        add(btnEdit);

        btnHapus = new JButton("Hapus");
        btnHapus.setBounds(320, 185, 100, 30);
        add(btnHapus);

        btnReset = new JButton("Reset");
        btnReset.setBounds(440, 185, 100, 30);
        add(btnReset);

        // Tabel dengan data contoh (hanya tampilan)
        String[] kolom = {"Kode", "Judul", "Pengarang", "Kategori", "Tahun"};
        Object[][] data = {
            {"B001", "Laskar Pelangi", "Andrea Hirata", "Novel", "2005"},
            {"B002", "Matematika Kelas X", "Tim Penulis", "Pelajaran", "2020"},
            {"B003", "Dunia Sophie", "Jostein Gaarder", "Novel", "1991"}
        };
        model = new DefaultTableModel(data, kolom);
        tabelBuku = new JTable(model);

        JScrollPane scroll = new JScrollPane(tabelBuku);
        scroll.setBounds(30, 245, 575, 220);
        add(scroll);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrameDataBuku().setVisible(true));
    }
}
