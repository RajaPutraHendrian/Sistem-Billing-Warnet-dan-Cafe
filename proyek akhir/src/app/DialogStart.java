package app;

import model.Komputer;
import javax.swing.*;
import java.awt.*;

public class DialogStart extends JDialog {
    public DialogStart(JFrame parent, Komputer pc) {
        super(parent, "Open Billing " + pc.getIdPC(), true);
        setSize(350, 250);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(45, 45, 50));
        setLayout(new GridLayout(5, 1, 10, 10));

        JLabel lblName = new JLabel("  Nama User:");
        lblName.setForeground(Color.WHITE);
        lblName.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblName);

        JTextField txtNama = new JTextField();
        styleField(txtNama);
        add(txtNama);

        JLabel lblDur = new JLabel("  Durasi (Jam):");
        lblDur.setForeground(Color.WHITE);
        lblDur.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        add(lblDur);

        JTextField txtDurasi = new JTextField("1");
        styleField(txtDurasi);
        add(txtDurasi);

        JButton btnSimpan = new JButton("OPEN");
        btnSimpan.setBackground(new Color(52, 152, 219));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setBorderPainted(false);
        btnSimpan.setFocusPainted(false);
        add(btnSimpan);

        btnSimpan.addActionListener(e -> {
            try {
                String nama = txtNama.getText().trim();

                // Validasi nama
                if (nama.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Nama user gak boleh kosong!",
                            "Ups, ada yang salah",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Validasi durasi
                String durasiText = txtDurasi.getText().trim();
                if (durasiText.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Durasi belum diisi nih!",
                            "Ups, ada yang salah",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int jam = Integer.parseInt(durasiText);

                if (jam <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Durasi minimal 1 jam ya!",
                            "Ups, ada yang salah",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (jam > 24) {
                    JOptionPane.showMessageDialog(this,
                            "Maksimal 24 jam ya bos!",
                            "Kelamaan tuh",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                // Semua validasi
                pc.startSesi(nama, jam);
                JOptionPane.showMessageDialog(this,
                        "Sesi berhasil dibuka!\nUser: " + nama + "\nDurasi: " + jam + " jam",
                        "Berhasil!",
                        JOptionPane.INFORMATION_MESSAGE);
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Durasi harus angka dong!",
                        "Input salah",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Ada error: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void styleField(JTextField field) {
        field.setBackground(new Color(60, 60, 65));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        field.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }
}