package app;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginAdmin extends JFrame {

    public LoginAdmin() {
        super("Warcafe Login");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setUndecorated(true);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30, 30, 35));
        add(mainPanel);

        JPanel card = new JPanel(new GridLayout(5, 1, 10, 10));
        card.setBackground(new Color(45, 45, 50));
        card.setBorder(new EmptyBorder(30, 40, 30, 40));

        JLabel lblTitle = new JLabel("LOGIN ADMIN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitle.setForeground(new Color(46, 204, 113)); // Hijau
        card.add(lblTitle);

        JTextField txtUser = new JTextField("admin");
        styleField(txtUser);
        card.add(txtUser);

        JPasswordField txtPass = new JPasswordField();
        styleField(txtPass);
        card.add(txtPass);

        JButton btnLogin = new JButton("LOG IN");
        styleButton(btnLogin, new Color(46, 204, 113));
        card.add(btnLogin);

        JButton btnExit = new JButton("KELUAR");
        styleButton(btnExit, new Color(231, 76, 60)); // Merah
        card.add(btnExit);

        mainPanel.add(card);

        btnLogin.addActionListener(e -> {
            if (txtUser.getText().equals("admin") && new String(txtPass.getPassword()).equals("admin")) {
                new MainDashboard().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Username atau Password salah!");
            }
        });

        btnExit.addActionListener(e -> System.exit(0));
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(60, 60, 65));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        SwingUtilities.invokeLater(() -> new LoginAdmin().setVisible(true));
    }
}