package Quis_pertemuan_8;

import javax.swing.*;
import java.awt.*;

public class FrameLogin extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin, btnBatal;

    public FrameLogin() {
        setTitle("Login Perpustakaan");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel lblJudul = new JLabel("LOGIN PERPUSTAKAAN", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Arial", Font.BOLD, 20));
        lblJudul.setBounds(20, 20, 345, 30);
        add(lblJudul);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setBounds(50, 80, 100, 25);
        add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(150, 80, 180, 25);
        add(txtUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(50, 120, 100, 25);
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(150, 120, 180, 25);
        add(txtPassword);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(100, 180, 90, 30);
        add(btnLogin);

        btnBatal = new JButton("Batal");
        btnBatal.setBounds(210, 180, 90, 30);
        add(btnBatal);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrameLogin().setVisible(true));
    }
}
