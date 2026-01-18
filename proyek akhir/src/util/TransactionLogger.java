package util;

import model.Komputer;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionLogger {
    private static final String LOG_FILE = "transaction_log.txt";

    public static boolean logTransaction(Komputer pc, double amountPaid, double change) {
        try {
            File file = new File(LOG_FILE);
            boolean fileExists = file.exists();

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
                if (!fileExists) {
                    writer.write("=".repeat(100));
                    writer.newLine();
                    writer.write("WARCAFE TRANSACTION LOG");
                    writer.newLine();
                    writer.write("=".repeat(100));
                    writer.newLine();
                    writer.write(String.format("%-20s %-10s %-8s %-20s %-8s %-10s %-10s %-12s %-10s %-10s",
                            "Waktu", "PC ID", "Tipe", "User", "Durasi", "Rent", "Cafe", "Total", "Dibayar",
                            "Kembalian"));
                    writer.newLine();
                    writer.write("-".repeat(100));
                    writer.newLine();
                }

                // Log transaksi
                String dateTime = LocalDateTime.now()
                        .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
                double rent = pc.hitungBiayaSewa();
                double cafe = pc.hitungBiayaCafe();
                double total = pc.hitungTotalTagihan();

                String logLine = String.format("%-20s %-10s %-8s %-20s %-8s %-10d %-10d %-12d %-10d %-10d",
                        dateTime,
                        pc.getIdPC(),
                        pc.getTipePC(),
                        pc.getNamaPelanggan(),
                        pc.getDurasiJam() + "h",
                        (int) rent,
                        (int) cafe,
                        (int) total,
                        (int) amountPaid,
                        (int) change);

                writer.write(logLine);
                writer.newLine();
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }
}
