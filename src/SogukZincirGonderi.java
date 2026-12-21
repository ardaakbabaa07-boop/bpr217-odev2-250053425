public class SogukZincirGonderi extends Gonderi {
    private final int minSicaklik;
    public SogukZincirGonderi(String takipNo, String gonderen, String alici, double agirlikKg, int minSicaklik) {
        super(takipNo, gonderen, alici, agirlikKg);
        if (minSicaklik < -25 || minSicaklik > 8)
            throw new IllegalArgumentException("Minimum sıcaklık -25 ile 8 derece arasında olmalı.");
        this.minSicaklik = minSicaklik;
    }
    public int getMinSicaklik() { return minSicaklik; }
    @Override public double ucretHesapla() { return 60 + agirlikUcreti(10) + (minSicaklik < 0 ? 80 : 40); }
    @Override public int teslimGunu() { return 2; }
    @Override public String toString() { return super.toString() + " | Soğuk zincir | " + minSicaklik + " °C"; }
}
