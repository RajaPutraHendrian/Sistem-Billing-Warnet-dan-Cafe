package model;

public class PCVipPlus extends Komputer {
    public PCVipPlus(String idPC) {
        super(idPC);
    }

    @Override
    public double hitungBiayaSewa() {
        // VIP++ lebih mahal: 12000 per jam
        return getDurasiJam() * 12000;
    }

    @Override
    public String getTipePC() {
        return "VIP++";
    }
}
