public class EkspresGonderi extends Gonderi {
    private final boolean ayniGun;
    public EkspresGonderi(String takipNo, String gonderen, String alici, double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }
    public boolean isAyniGun() { return ayniGun; }
    @Override public double ucretHesapla() { return 70 + agirlikUcreti(12) + (ayniGun ? 50 : 0); }
    @Override public int teslimGunu() { return ayniGun ? 0 : 1; }
    @Override public String toString() { return super.toString() + " | Ekspres | Aynı gün: " + ayniGun; }
}
