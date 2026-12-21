public class UluslararasiGonderi extends Gonderi {
    private final String ulke;
    private final double gumrukBedeli;
    public UluslararasiGonderi(String takipNo, String gonderen, String alici, double agirlikKg, String ulke, double gumrukBedeli) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (ulke == null || ulke.isBlank()) throw new IllegalArgumentException("Ülke boş olamaz.");
        if (!(gumrukBedeli >= 0) || !Double.isFinite(gumrukBedeli)) throw new IllegalArgumentException("Gümrük bedeli negatif olamaz.");
        this.ulke = ulke;
        this.gumrukBedeli = gumrukBedeli;
    }
    public String getUlke() { return ulke; }
    public double getGumrukBedeli() { return gumrukBedeli; }
    @Override public double ucretHesapla() { return 150 + agirlikUcreti(25) + gumrukBedeli; }
    @Override public int teslimGunu() { return 7; }
    @Override public String toString() { return super.toString() + " | Uluslararası | " + ulke + " | Gümrük: " + gumrukBedeli; }
}
