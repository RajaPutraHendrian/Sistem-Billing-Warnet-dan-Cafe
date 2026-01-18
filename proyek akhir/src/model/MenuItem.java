package model;

public class MenuItem {
    private String nama;
    private double harga;

    public MenuItem(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    @Override
    public String toString() {
        return nama + " - Rp " + (int)harga;
    }
}