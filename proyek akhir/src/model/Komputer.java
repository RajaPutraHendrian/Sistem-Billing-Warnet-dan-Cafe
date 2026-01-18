package model;

import java.util.ArrayList;

public abstract class Komputer {
    private String idPC;
    private String namaPelanggan;
    private int durasiJam;
    private boolean isAktif;
    private ArrayList<MenuItem> listPesananCafe;

    public Komputer(String idPC) {
        this.idPC = idPC;
        this.isAktif = false;
        this.listPesananCafe = new ArrayList<>();
    }

    public void startSesi(String nama, int durasi) {
        this.namaPelanggan = nama;
        this.durasiJam = durasi;
        this.isAktif = true;
    }

    public void stopSesi() {
        this.namaPelanggan = null;
        this.durasiJam = 0;
        this.isAktif = false;
        this.listPesananCafe.clear();
    }

    public void extendDurasi(int jamTambahan) {
        if (this.isAktif && jamTambahan > 0) {
            this.durasiJam += jamTambahan;
        }
    }

    public void tambahPesanan(MenuItem item) {
        listPesananCafe.add(item);
    }

    public double hitungBiayaCafe() {
        double total = 0;
        for (MenuItem m : listPesananCafe)
            total += m.getHarga();
        return total;
    }

    public void hapusPesanan(int index) {
        if (index >= 0 && index < listPesananCafe.size()) {
            listPesananCafe.remove(index);
        }
    }

    public ArrayList<MenuItem> getListPesanan() {
        return listPesananCafe;
    }

    public String getMenuAsString() {
        if (listPesananCafe.isEmpty())
            return "NONE";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < listPesananCafe.size(); i++) {
            MenuItem m = listPesananCafe.get(i);
            sb.append(m.getNama()).append("-").append((int) m.getHarga());
            if (i < listPesananCafe.size() - 1)
                sb.append(";");
        }
        return sb.toString();
    }

    public void loadMenuFromString(String data) {
        if (data.equals("NONE") || data.isEmpty())
            return;
        String[] items = data.split(";");
        for (String item : items) {
            String[] parts = item.split("-");
            if (parts.length == 2) {
                this.tambahPesanan(new MenuItem(parts[0], Double.parseDouble(parts[1])));
            }
        }
    }

    public abstract double hitungBiayaSewa();

    public abstract String getTipePC();

    public double hitungTotalTagihan() {
        return hitungBiayaSewa() + hitungBiayaCafe();
    }

    public String getIdPC() {
        return idPC;
    }

    public String getNamaPelanggan() {
        return namaPelanggan;
    }

    public int getDurasiJam() {
        return durasiJam;
    }

    public boolean isAktif() {
        return isAktif;
    }
}