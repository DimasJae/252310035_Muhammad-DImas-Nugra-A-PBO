package Quis_pertemuan_8;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
 
public class FramePeminjaman extends JFrame {
 
    private JTextField txtNama, txtTglPinjam, txtTglKembali;
    private JComboBox<String> cmbBuku;
    private JRadioButton rbDipinjam, rbDikembalikan;
    private JCheckBox chkSetuju;
    private JButton btnPinjam, btnKembali, btnReset;
    private JTable tabelPinjam;
    private DefaultTableModel model;
 
    public FramePeminjaman() {
        setTitle("Peminjaman Buku");
        setSize(650, 540);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 255, 240));
 
        JLabel lblJudul = new JLabel("PEMINJAMAN BUKU", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        lblJudul.setBounds(20, 15, 600, 30);
        add(lblJudul);
 
        JLabel lblNama = new JLabel("Nama Peminjam");
        lblNama.setBounds(30, 65, 110, 25);
        add(lblNama);
        txtNama = new JTextField();
        txtNama.setBounds(150, 65, 180, 25);
        add(txtNama);
 
        JLabel lblBuku = new JLabel("Judul Buku");
        lblBuku.setBounds(30, 100, 110, 25);
        add(lblBuku);
        cmbBuku = new JComboBox<>(new String[] {"Laskar Pelangi", "Matematika Kelas X", "Dunia Sophie"});
        cmbBuku.setBounds(150, 100, 180, 25);
        add(cmbBuku);
 
        JLabel lblPinjam = new JLabel("Tanggal Pinjam");
        lblPinjam.setBounds(360, 65, 110, 25);
        add(lblPinjam);
        txtTglPinjam = new JTextField("27-11-2026");
        txtTglPinjam.setBounds(470, 65, 130, 25);
        add(txtTglPinjam);
 
        JLabel lblKembali = new JLabel("Tanggal Kembali");
        lblKembali.setBounds(360, 100, 110, 25);
        add(lblKembali);
        txtTglKembali = new JTextField("04-12-2026");
        txtTglKembali.setBounds(470, 100, 130, 25);
        add(txtTglKembali);
 
        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(30, 140, 110, 25);
        add(lblStatus);
 
        rbDipinjam = new JRadioButton("Dipinjam", true);
        rbDipinjam.setBounds(150, 140, 100, 25);
        rbDipinjam.setOpaque(false);
        add(rbDipinjam);
 
        rbDikembalikan = new JRadioButton("Dikembalikan");
        rbDikembalikan.setBounds(260, 140, 120, 25);
        rbDikembalikan.setOpaque(false);
        add(rbDikembalikan);
 
        ButtonGroup grupStatus = new ButtonGroup();
        grupStatus.add(rbDipinjam);
        grupStatus.add(rbDikembalikan);
 
        chkSetuju = new JCheckBox("Saya setuju dengan peraturan perpustakaan");
        chkSetuju.setBounds(30, 175, 350, 25);
        chkSetuju.setOpaque(false);
        add(chkSetuju);
 
        btnPinjam = new JButton("Pinjam");
        btnPinjam.setBounds(120, 215, 110, 30);
        add(btnPinjam);
 
        btnKembali = new JButton("Kembalikan");
        btnKembali.setBounds(250, 215, 110, 30);
        add(btnKembali);
 
        btnReset = new JButton("Reset");
        btnReset.setBounds(380, 215, 110, 30);
        add(btnReset);
 
        // Tabel dengan data contoh (hanya tampilan)
        String[] kolom = {"Nama", "Judul Buku", "Tgl Pinjam", "Tgl Kembali", "Status"};
        Object[][] data = {
            {"Budi", "Laskar Pelangi", "20-11-2026", "27-11-2026", "Dikembalikan"},
            {"Siti", "Dunia Sophie", "25-11-2026", "02-12-2026", "Dipinjam"}
        };
        model = new DefaultTableModel(data, kolom);
        tabelPinjam = new JTable(model);
 
        JScrollPane scroll = new JScrollPane(tabelPinjam);
        scroll.setBounds(30, 270, 575, 215);
        add(scroll);
    }
 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FramePeminjaman().setVisible(true));
    }
}
 