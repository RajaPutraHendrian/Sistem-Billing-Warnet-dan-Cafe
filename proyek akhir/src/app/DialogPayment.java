package app;

import model.Komputer;
import javax.swing.*;
import java.awt.*;

public class DialogPayment extends JDialog {
    private double totalBill;
    private JTextField txtPaid;
    private JLabel lblChange;
    private boolean paymentConfirmed = false;
    private double amountPaid;
    private double change;

    public DialogPayment(JFrame parent, Komputer pc) {
        super(parent, "Pembayaran - " + pc.getIdPC(), true);
        this.totalBill = pc.hitungTotalTagihan();

        setSize(450, 400);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(45, 45, 50));
        setLayout(new BorderLayout(10, 10));

        // Panel info
        JPanel pnlInfo = new JPanel(new GridLayout(7, 2, 10, 10));
        pnlInfo.setBackground(new Color(45, 45, 50));
        pnlInfo.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        // Customer info
        addLabelTo(pnlInfo, "User:");
        addValueTo(pnlInfo, pc.getNamaPelanggan());

        addLabelTo(pnlInfo, "Durasi:");
        addValueTo(pnlInfo, pc.getDurasiJam() + " jam");

        addLabelTo(pnlInfo, "Tagihan PC:");
        addValueTo(pnlInfo, "Rp " + String.format("%,d", (int) pc.hitungBiayaSewa()));

        addLabelTo(pnlInfo, "Tagihan Cafe:");
        addValueTo(pnlInfo, "Rp " + String.format("%,d", (int) pc.hitungBiayaCafe()));

        addLabelTo(pnlInfo, "TOTAL:");
        JLabel lblTotal = new JLabel("Rp " + String.format("%,d", (int) totalBill));
        lblTotal.setForeground(new Color(46, 204, 113));
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        pnlInfo.add(lblTotal);

        addLabelTo(pnlInfo, "Uang Dibayar:");
        txtPaid = new JTextField();
        txtPaid.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txtPaid.setBackground(new Color(60, 60, 65));
        txtPaid.setForeground(Color.WHITE);
        txtPaid.setCaretColor(Color.WHITE);
        pnlInfo.add(txtPaid);

        addLabelTo(pnlInfo, "Kembalian:");
        lblChange = new JLabel("Rp 0");
        lblChange.setForeground(new Color(243, 156, 18));
        lblChange.setFont(new Font("Segoe UI", Font.BOLD, 16));
        pnlInfo.add(lblChange);

        add(pnlInfo, BorderLayout.CENTER);

        // Panel buttons
        JPanel pnlButtons = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlButtons.setBackground(new Color(45, 45, 50));
        pnlButtons.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JButton btnCalculate = new JButton("HITUNG");
        btnCalculate.setBackground(new Color(52, 152, 219));
        btnCalculate.setForeground(Color.BLACK);
        btnCalculate.setFocusPainted(false);
        btnCalculate.setFont(new Font("Segoe UI", Font.BOLD, 14));
        pnlButtons.add(btnCalculate);

        JButton btnConfirm = new JButton("KONFIRMASI");
        btnConfirm.setBackground(new Color(46, 204, 113));
        btnConfirm.setForeground(Color.BLACK);
        btnConfirm.setFocusPainted(false);
        btnConfirm.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnConfirm.setEnabled(false);
        pnlButtons.add(btnConfirm);

        add(pnlButtons, BorderLayout.SOUTH);

        // Events
        btnCalculate.addActionListener(e -> {
            try {
                double paid = Double.parseDouble(txtPaid.getText().trim());

                if (paid < totalBill) {
                    JOptionPane.showMessageDialog(this,
                            "Uangnya kurang dari total tagihan!",
                            "Uang Kurang",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }

                change = paid - totalBill;
                amountPaid = paid;
                lblChange.setText("Rp " + String.format("%,d", (int) change));
                btnConfirm.setEnabled(true);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Masukkan jumlah yang valid!",
                        "Input Salah",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnConfirm.addActionListener(e -> {
            paymentConfirmed = true;
            dispose();
        });
    }

    private void addLabelTo(JPanel panel, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(lbl);
    }

    private void addValueTo(JPanel panel, String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.LIGHT_GRAY);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(lbl);
    }

    public boolean isPaymentConfirmed() {
        return paymentConfirmed;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public double getChange() {
        return change;
    }
}
