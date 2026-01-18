package app;

import model.Komputer;
import model.MenuItem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DialogManageOrders extends JDialog {
    private JTable tblOrders;
    private DefaultTableModel tableModel;
    private Komputer pc;

    public DialogManageOrders(JFrame parent, Komputer pc) {
        super(parent, "Kelola Pesanan - " + pc.getIdPC(), true);
        this.pc = pc;

        setSize(500, 400);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(45, 45, 50));
        setLayout(new BorderLayout());

        // Header
        JLabel lblHeader = new JLabel("  Pesanan untuk " + pc.getNamaPelanggan());
        lblHeader.setForeground(Color.WHITE);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(lblHeader, BorderLayout.NORTH);

        // Table
        String[] cols = { "No   ", "Nama Item", "Harga" };
        tableModel = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblOrders = new JTable(tableModel);
        tblOrders.setRowHeight(30);
        tblOrders.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        refreshTable();

        JScrollPane scroll = new JScrollPane(tblOrders);
        add(scroll, BorderLayout.CENTER);

        // Buttons
        JPanel pnlButtons = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlButtons.setBackground(new Color(45, 45, 50));
        pnlButtons.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton btnDelete = new JButton("HAPUS YANG DIPILIH");
        btnDelete.setBackground(new Color(231, 76, 60));
        btnDelete.setForeground(Color.BLACK);
        btnDelete.setFocusPainted(false);

        JButton btnClose = new JButton("TUTUP");
        btnClose.setBackground(new Color(52, 152, 219));
        btnClose.setForeground(Color.BLACK);
        btnClose.setFocusPainted(false);

        pnlButtons.add(btnDelete);
        pnlButtons.add(btnClose);
        add(pnlButtons, BorderLayout.SOUTH);

        // Events
        btnDelete.addActionListener(e -> {
            int row = tblOrders.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih item yang mau dihapus!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Hapus item ini?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                pc.hapusPesanan(row);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Item berhasil dihapus!");
            }
        });

        btnClose.addActionListener(e -> dispose());
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        int no = 1;
        for (MenuItem item : pc.getListPesanan()) {
            tableModel.addRow(new Object[] {
                    no++,
                    item.getNama(),
                    "Rp " + String.format("%,d", (int) item.getHarga())
            });
        }

        if (pc.getListPesanan().isEmpty()) {
            // Show empty message
            tableModel.addRow(new Object[] { "--", "Belum ada pesanan", "--" });
        }
    }
}
