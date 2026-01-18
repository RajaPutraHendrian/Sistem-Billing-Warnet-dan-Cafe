package model;

public class PCVip extends Komputer {
    public PCVip(String idPC) { super(idPC); }

    @Override
    public double hitungBiayaSewa() {
        return getDurasiJam() * 8000;
    }

    @Override
    public String getTipePC() { return "VIP"; }
}