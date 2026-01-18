package model;

public class PCReguler extends Komputer {
    public PCReguler(String idPC) { super(idPC); }

    @Override
    public double hitungBiayaSewa() {
        return getDurasiJam() * 4000;
    }

    @Override
    public String getTipePC() { return "Reguler"; }
}