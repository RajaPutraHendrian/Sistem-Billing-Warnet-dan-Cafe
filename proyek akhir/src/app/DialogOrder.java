package app;

import model.Komputer;
import model.MenuItem;
import javax.swing.*;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

public class DialogOrder extends JDialog {
    public DialogOrder(JFrame parent, Komputer pc) {
        super(parent, "Pesan Menu - " + pc.getNamaPelanggan(), true);
        setSize(400, 300);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(45, 45, 50));
        setLayout(new GridLayout(5, 2, 10, 15));

        JLabel lblInfo = new JLabel("  Pilih Menu:");
        lblInfo.setForeground(Color.WHITE);
        lblInfo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        add(lblInfo);
        add(new JLabel("")); // Spacer

        MenuItem[] items = {
                new MenuItem("Indomie Goreng", 10000),
                new MenuItem("Nasi Goreng", 15000),
                new MenuItem("Air Mineral", 4000),
                new MenuItem("Sprite", 6000),
                new MenuItem("Pulpy Orange", 6000),
                new MenuItem("Coca Cola", 6000),
                new MenuItem("Es Teh Manis", 5000),
                new MenuItem("Kopi Hitam", 3000),
                new MenuItem("Kopi Susu", 4000),
                new MenuItem("Cappucino", 5000),
                new MenuItem("Kacang Atom", 5000),
                new MenuItem("Chitato", 8000),
                new MenuItem("Oishi", 8000),
                new MenuItem("Oreo", 7000)
        };
        JComboBox<MenuItem> cmb = new JComboBox<>(items);
        cmb.setBackground(Color.WHITE);
        add(cmb);

        JLabel lblQty = new JLabel("  Jumlah:");
        lblQty.setForeground(Color.WHITE);
        lblQty.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        add(lblQty);

        SpinnerNumberModel spinnerModel = new SpinnerNumberModel(1, 1, 10, 1);
        JSpinner spnQty = new JSpinner(spinnerModel);
        spnQty.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        add(spnQty);

        JButton btnAdd = new JButton("TAMBAH KE TAGIHAN");
        btnAdd.setBackground(new Color(243, 156, 18));
        btnAdd.setForeground(Color.WHITE);
        btnAdd.setBorderPainted(false);
        btnAdd.setFocusPainted(false);
        add(btnAdd);

        JButton btnManage = new JButton("LIHAT PESANAN");
        btnManage.setBackground(new Color(52, 152, 219));
        btnManage.setForeground(Color.WHITE);
        btnManage.setBorderPainted(false);
        btnManage.setFocusPainted(false);
        add(btnManage);

        btnAdd.addActionListener(e -> {
            MenuItem item = (MenuItem) cmb.getSelectedItem();
            int qty = (int) spnQty.getValue();

            for (int i = 0; i < qty; i++) {
                pc.tambahPesanan(item);
            }

            JOptionPane.showMessageDialog(this,
                    qty + "x " + item.getNama() + " berhasil ditambahkan!",
                    "Sukses",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        btnManage.addActionListener(e -> {
            new DialogManageOrders((JFrame) parent, pc).setVisible(true);
        });
    }
}