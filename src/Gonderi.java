public abstract class Gonderi {
    private final String takipNo, gonderen, alici;
    private final double agirlikKg;
    public Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {
        if (takipNo == null || !takipNo.startsWith("KG") || takipNo.length() != 8)
            throw new IllegalArgumentException("Takip no KG ile başlayan sekiz karakter olmalı.");
        if (gonderen == null || gonderen.isBlank() || alici == null || alici.isBlank())
            throw new IllegalArgumentException("Gönderen ve alıcı boş olamaz.");
        if (!(agirlikKg > 0 && agirlikKg <= 50))
            throw new IllegalArgumentException("Ağırlık 0'dan büyük, en fazla 50 kg olmalı.");
        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikKg = agirlikKg;
    }
    public String getTakipNo() { return takipNo; }
    public String getGonderen() { return gonderen; }
    public String getAlici() { return alici; }
    public double getAgirlikKg() { return agirlikKg; }
    public abstract double ucretHesapla();
    public abstract int teslimGunu();
    protected double agirlikUcreti(double kgBasinaUcret) { return agirlikKg * kgBasinaUcret; }
    public double ucretHesapla(double indirimYuzdesi) {
        if (!(indirimYuzdesi >= 0 && indirimYuzdesi <= 50))
            throw new IllegalArgumentException("İndirim %0-50 arasında olmalı.");
        return ucretHesapla() * (1 - indirimYuzdesi / 100);
    }
    @Override public String toString() { return takipNo + " | " + gonderen + " -> " + alici + " | " + agirlikKg + " kg"; }
    public final void etiketYazdir() {
        System.out.println("------------------------------");
        System.out.println("Takip: " + takipNo + " | Alıcı: " + alici);
        System.out.printf("Ücret: %.2f TL | Teslim: %d gün%n", ucretHesapla(), teslimGunu());
        System.out.println("------------------------------");
    }
}
