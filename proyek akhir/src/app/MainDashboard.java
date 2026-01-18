package app;

import model.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.util.ArrayList;

public class MainDashboard extends JFrame {

    private JTable tblData;
    private DefaultTableModel tableModel;
    public static ArrayList<Komputer> listPC;

    public MainDashboard() {
        super("Warcafe: Command Center");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(30, 30, 35));

        // LOAD DATA
        listPC = DatabaseHandler.loadFromTxt();

        // Header
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(20, 20, 25));
        pnlHeader.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTitle = new JLabel("WARCAFE DASHBOARD");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitle.setForeground(new Color(52, 152, 219)); // Biru
        pnlHeader.add(lblTitle, BorderLayout.WEST);

        // Statistics Panel
        JPanel pnlStats = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        pnlStats.setBackground(new Color(20, 20, 25));

        JLabel lblStats = new JLabel(getStatistics());
        lblStats.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblStats.setForeground(new Color(149, 165, 166));
        pnlStats.add(lblStats);
        pnlHeader.add(pnlStats, BorderLayout.CENTER);

        // Logout button
        JButton btnLogout = new JButton("LOG OUT");
        styleButton(btnLogout, new Color(231, 76, 60));
        pnlHeader.add(btnLogout, BorderLayout.EAST);
        add(pnlHeader, BorderLayout.NORTH);

        // Buttons
        JPanel pnlAction = new JPanel(new GridLayout(1, 4, 20, 0));
        pnlAction.setBackground(new Color(30, 30, 35));
        pnlAction.setBorder(new EmptyBorder(20, 20, 10, 20));

        JButton btnStart = new JButton("START SESSION");
        styleButton(btnStart, new Color(46, 204, 113));

        JButton btnExtend = new JButton("TAMBAH WAKTU");
        styleButton(btnExtend, new Color(155, 89, 182));

        JButton btnCafe = new JButton("PESAN MENU");
        styleButton(btnCafe, new Color(243, 156, 18));

        JButton btnStop = new JButton("CHECKOUT");
        styleButton(btnStop, new Color(231, 76, 60));

        pnlAction.add(btnStart);
        pnlAction.add(btnExtend);
        pnlAction.add(btnCafe);
        pnlAction.add(btnStop);

        JPanel pnlCenter = new JPanel(new BorderLayout());
        pnlCenter.setBackground(new Color(30, 30, 35));
        pnlCenter.add(pnlAction, BorderLayout.NORTH);

        // Meja
        String[] cols = { "PC ID", "TIPE", "STATUS", "USER", "DURASI", "BILL PC", "BILL CAFE", "TOTAL" };
        tableModel = new DefaultTableModel(cols, 0);

        tblData = new JTable(tableModel);
        tblData.setRowHeight(40);
        tblData.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tblData.setGridColor(new Color(60, 60, 60));
        tblData.setShowVerticalLines(false);

        JTableHeader header = tblData.getTableHeader();
        header.setBackground(new Color(45, 45, 50));
        header.setForeground(new Color(46, 204, 113));
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setOpaque(true);

        JScrollPane scroll = new JScrollPane(tblData);
        scroll.getViewport().setBackground(new Color(240, 240, 240));
        scroll.setBorder(new EmptyBorder(10, 20, 20, 20));

        pnlCenter.add(scroll, BorderLayout.CENTER);
        add(pnlCenter, BorderLayout.CENTER);

        refreshTable();

        // EVENTS
        btnStart.addActionListener(e -> {
            int row = tblData.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih PC dulu!");
                return;
            }
            Komputer pc = listPC.get(row);
            if (pc.isAktif()) {
                JOptionPane.showMessageDialog(this, "PC lagi dipake!");
                return;
            }

            new DialogStart(this, pc).setVisible(true);
            refreshTable();
            DatabaseHandler.saveToTxt(listPC);
        })

        ;

        btnExtend.addActionListener(e -> {
            int row = tblData.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih PC dulu!");
                return;
            }
            Komputer pc = listPC.get(row);
            if (!pc.isAktif()) {
                JOptionPane.showMessageDialog(this, "PC belum nyala!");
                return;
            }

            String input = JOptionPane.showInputDialog(this,
                    "Durasi sekarang: " + pc.getDurasiJam() + " jam\n" +
                            "Tambah berapa jam?",
                    "Tambah Waktu",
                    JOptionPane.QUESTION_MESSAGE);

            if (input != null && !input.trim().isEmpty()) {
                try {
                    int jamTambahan = Integer.parseInt(input.trim());
                    if (jamTambahan <= 0) {
                        JOptionPane.showMessageDialog(this,
                                "Durasi harus lebih dari 0!",
                                "Input Salah",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }

                    pc.extendDurasi(jamTambahan);
                    refreshTable();
                    DatabaseHandler.saveToTxt(listPC);

                    JOptionPane.showMessageDialog(this,
                            "Durasi berhasil ditambah " + jamTambahan + " jam!\n" +
                                    "Total baru: " + pc.getDurasiJam() + " jam",
                            "Sukses",
                            JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Harus angka dong!",
                            "Input Salah",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnCafe.addActionListener(e -> {
            int row = tblData.getSelectedRow();
            if (row == -1)
                return;
            Komputer pc = listPC.get(row);
            if (!pc.isAktif()) {
                JOptionPane.showMessageDialog(this, "PC lagi offline!");
                return;
            }

            new DialogOrder(this, pc).setVisible(true);
            refreshTable();
            DatabaseHandler.saveToTxt(listPC);
        });

        btnStop.addActionListener(e -> {
            int row = tblData.getSelectedRow();
            if (row == -1)
                return;
            Komputer pc = listPC.get(row);
            if (!pc.isAktif())
                return;

            // Hitung biaya
            double biayaSewa = pc.hitungBiayaSewa();
            double biayaCafe = pc.hitungBiayaCafe();
            double total = pc.hitungTotalTagihan();

            // Detail billing
            String message = String.format(
                    "CHECKOUT DETAILS\n\n" +
                            "PC ID        : %s (%s)\n" +
                            "User         : %s\n" +
                            "Durasi     : %d jam\n" +
                            "-----------------------------\n" +
                            "Rent Bill    : Rp %,d\n" +
                            "Cafe Bill    : Rp %,d\n" +
                            "-----------------------------\n" +
                            "TOTAL        : Rp %,d\n\n" +
                            "Lanjut ke pembayaran?",
                    pc.getIdPC(),
                    pc.getTipePC(),
                    pc.getNamaPelanggan(),
                    pc.getDurasiJam(),
                    (int) biayaSewa,
                    (int) biayaCafe,
                    (int) total);

            int confirm = JOptionPane.showConfirmDialog(this, message,
                    "Confirm Checkout", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                // Tampilkan pembayaran
                DialogPayment paymentDialog = new DialogPayment(this, pc);
                paymentDialog.setVisible(true);

                if (paymentDialog.isPaymentConfirmed()) {
                    // Log transaksi
                    boolean logged = util.TransactionLogger.logTransaction(
                            pc,
                            paymentDialog.getAmountPaid(),
                            paymentDialog.getChange());

                    // simpan struk
                    boolean receiptSaved = util.Receipt.saveReceipt(pc);

                    // Stop sesi
                    pc.stopSesi();
                    refreshTable();
                    DatabaseHandler.saveToTxt(listPC);

                    // Pesan berhasil
                    String successMsg = String.format(
                            "Pembayaran Berhasil!\n\n" +
                                    "Total: Rp %,d\n" +
                                    "Dibayar: Rp %,d\n" +
                                    "Kembalian: Rp %,d",
                            (int) total,
                            (int) paymentDialog.getAmountPaid(),
                            (int) paymentDialog.getChange());

                    if (receiptSaved) {
                        successMsg += "\n\nStruk berhasil disimpan di file txt.";
                    }
                    if (logged) {
                        successMsg += "\nTransaksi telah dicatat!.";
                    }

                    JOptionPane.showMessageDialog(this, successMsg, "Sukses",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        btnLogout.addActionListener(e -> {
            DatabaseHandler.saveToTxt(listPC);

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Data sudah disimpan.\nYakin ingin log out?",
                    "Konfirmasi Logout",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                new LoginAdmin().setVisible(true);
                this.dispose();
            }
        });
    }

    private void styleButton(JButton btn, Color color) {
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private String getStatistics() {
        int totalPC = listPC.size();
        int activePC = 0;
        int currentRevenue = 0;

        for (Komputer pc : listPC) {
            if (pc.isAktif()) {
                activePC++;
                currentRevenue += pc.hitungTotalTagihan();
            }
        }

        double utilization = totalPC > 0 ? (activePC * 100.0 / totalPC) : 0;

        // Baca total pendapatan dari transaction log
        int totalRevenue = getTotalRevenueFromLog();

        return String.format(
                "Total PC: %d | Aktif: %d | Penggunaan: %.1f%% | Pendapatan Total: Rp %,d | Sesi Aktif: Rp %,d",
                totalPC, activePC, utilization, totalRevenue, currentRevenue);
    }

    private int getTotalRevenueFromLog() {
        int total = 0;
        java.io.File file = new java.io.File("transaction_log.txt");

        if (!file.exists()) {
            return 0;
        }

        try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Skip header dan separator
                if (line.startsWith("=") || line.startsWith("-") ||
                        line.contains("TRANSACTION LOG") || line.contains("Date/Time")) {
                    continue;
                }

                // Parse data line
                if (!line.trim().isEmpty()) {
                    String[] parts = line.trim().split("\\s+");
                    // Format: Date Time PCID Type Customer Duration Rent Cafe Total Paid Change
                    if (parts.length >= 9) {
                        try {
                            // Total ada di index 8 (kolom ke-9)
                            total += Integer.parseInt(parts[8]);
                        } catch (NumberFormatException e) {
                            // Skip baris yang tidak valid
                        }
                    }
                }
            }
        } catch (java.io.IOException e) {
            // Return 0 kalau error
        }

        return total;
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Komputer k : listPC) {
            String status = k.isAktif() ? "ONLINE" : "OFFLINE";
            String nama = (k.getNamaPelanggan() == null) ? "-" : k.getNamaPelanggan();
            String durasi = k.isAktif() ? k.getDurasiJam() + " Jam" : "-";

            double sewa = k.isAktif() ? k.hitungBiayaSewa() : 0;
            double cafe = k.isAktif() ? k.hitungBiayaCafe() : 0;

            tableModel.addRow(new Object[] {
                    k.getIdPC(),
                    k.getTipePC(),
                    status,
                    nama,
                    durasi,
                    (int) sewa,
                    (int) cafe,
                    (int) (sewa + cafe)
            });
        }
    }
}