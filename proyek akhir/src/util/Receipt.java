package util;

import model.Komputer;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public static String generateReceipt(Komputer pc) {
        StringBuilder sb = new StringBuilder();
        sb.append("===========================================\n");
        sb.append("         WARCAFE WARNET & CAFE          \n");
        sb.append("===========================================\n");
        sb.append("Tanggal/Waktu: ").append(getCurrentDateTime()).append("\n");
        sb.append("-------------------------------------------\n");
        sb.append("ID PC      : ").append(pc.getIdPC()).append("\n");
        sb.append("Tipe       : ").append(pc.getTipePC()).append("\n");
        sb.append("Pelanggan  : ").append(pc.getNamaPelanggan()).append("\n");
        sb.append("Durasi     : ").append(pc.getDurasiJam()).append(" hours\n");
        sb.append("-------------------------------------------\n");

        double biayaSewa = pc.hitungBiayaSewa();
        double biayaCafe = pc.hitungBiayaCafe();
        double total = pc.hitungTotalTagihan();

        sb.append(String.format("Rent       : Rp %,10d\n", (int) biayaSewa));
        sb.append(String.format("Cafe       : Rp %,10d\n", (int) biayaCafe));
        sb.append("-------------------------------------------\n");
        sb.append(String.format("TOTAL      : Rp %,10d\n", (int) total));
        sb.append("===========================================\n");
        sb.append("         Thank you for visiting!          \n");
        sb.append("===========================================\n");

        return sb.toString();
    }

    public static boolean saveReceipt(Komputer pc) {
        try {
            // Buat file struk
            File dir = new File("receipts");
            if (!dir.exists()) {
                dir.mkdir();
            }

            // Nama file dengan waktu
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = "receipts/receipt_" + pc.getIdPC() + "_" + timestamp + ".txt";

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
                writer.write(generateReceipt(pc));
            }

            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static String getCurrentDateTime() {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }
}
