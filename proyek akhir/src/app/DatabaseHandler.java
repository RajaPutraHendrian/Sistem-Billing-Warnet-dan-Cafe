package app;

import model.*;
import java.io.*;
import java.util.ArrayList;

public class DatabaseHandler {
    private static final String FILE_NAME = "database_warnet.txt";

    public static void saveToTxt(ArrayList<Komputer> listPC) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Komputer pc : listPC) {
                // FORMAT: ID|TIPE|AKTIF|USER|DURASI|MENU
                String line = String.format("%s|%s|%s|%s|%d|%s",
                        pc.getIdPC(),
                        pc.getTipePC(),
                        pc.isAktif(),
                        (pc.getNamaPelanggan() == null ? "null" : pc.getNamaPelanggan()),
                        pc.getDurasiJam(),
                        pc.getMenuAsString());
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Failed to save database!\nError: " + e.getMessage(),
                    "Error Database",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public static ArrayList<Komputer> loadFromTxt() {
        ArrayList<Komputer> list = new ArrayList<>();
        File file = new File(FILE_NAME);

        // Data Default jika file belum ada
        if (!file.exists()) {
            // 3 PC VIP++
            list.add(new PCVipPlus("VIPPLUS-01"));
            list.add(new PCVipPlus("VIPPLUS-02"));
            list.add(new PCVipPlus("VIPPLUS-03"));

            // 5 PC VIP
            list.add(new PCVip("VIP-04"));
            list.add(new PCVip("VIP-05"));
            list.add(new PCVip("VIP-06"));
            list.add(new PCVip("VIP-07"));
            list.add(new PCVip("VIP-08"));

            // 10 PC Reguler
            list.add(new PCReguler("REG-09"));
            list.add(new PCReguler("REG-10"));
            list.add(new PCReguler("REG-11"));
            list.add(new PCReguler("REG-12"));
            list.add(new PCReguler("REG-13"));
            list.add(new PCReguler("REG-14"));
            list.add(new PCReguler("REG-15"));
            list.add(new PCReguler("REG-16"));
            list.add(new PCReguler("REG-17"));
            list.add(new PCReguler("REG-18"));

            saveToTxt(list);
            return list;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length < 6)
                    continue;

                String id = parts[0];
                String tipe = parts[1];
                boolean isAktif = Boolean.parseBoolean(parts[2]);
                String nama = parts[3].equals("null") ? null : parts[3];
                int durasi = Integer.parseInt(parts[4]);
                String menuData = parts[5];

                Komputer pc;
                if (tipe.equals("VIP++")) {
                    pc = new PCVipPlus(id);
                } else if (tipe.equals("VIP")) {
                    pc = new PCVip(id);
                } else {
                    pc = new PCReguler(id);
                }

                if (isAktif) {
                    pc.startSesi(nama, durasi);
                }
                pc.loadMenuFromString(menuData);
                list.add(pc);
            }
        } catch (IOException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Failed to load database!\nUsing default data.\nError: " + e.getMessage(),
                    "Error Database",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            e.printStackTrace();
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Database file is corrupted!\nSome data may be lost.",
                    "Error Parsing",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            e.printStackTrace();
        }
        return list;
    }
}