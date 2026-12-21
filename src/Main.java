public class Main {
    public static void main(String[] args) {
        System.out.println("BPR217 Ödev 2 | Arda Akbaba | 250053425");
        Gonderi[] gonderiler = {
            new StandartGonderi("KG104501", "Deniz Kaya", "Ece Akın", 3),
            new StandartGonderi("KG104502", "Mert Şen", "Selin Koç", 4.5),
            new EkspresGonderi("KG104503", "Ece Akın", "Deniz Kaya", 2, true),
            new EkspresGonderi("KG104504", "Derya Acar", "Mert Şen", 5, false),
            new SogukZincirGonderi("KG104505", "Selin Koç", "Barış Yıldız", 6, -10),
            new SogukZincirGonderi("KG104506", "Barış Yıldız", "Derya Acar", 3, 4),
            new UluslararasiGonderi("KG104507", "Mert Şen", "Deniz Kaya", 8, "Almanya", 45),
            new UluslararasiGonderi("KG104508", "Ece Akın", "Selin Koç", 2, "Fransa", 0)
        };
        double toplamCiro = 0;
        int toplamTeslimGunu = 0;
        Gonderi enPahali = gonderiler[0];
        for (Gonderi gonderi : gonderiler) {
            gonderi.etiketYazdir();
            toplamCiro += gonderi.ucretHesapla();
            toplamTeslimGunu += gonderi.teslimGunu();
            if (gonderi.ucretHesapla() > enPahali.ucretHesapla()) enPahali = gonderi;
        }
        System.out.printf("Toplam ciro: %.2f TL%n", toplamCiro);
        System.out.println("En pahalı gönderi: " + enPahali.getTakipNo());
        System.out.printf("Ortalama teslim: %.2f gün%n", (double) toplamTeslimGunu / gonderiler.length);
        int ayniGunSayisi = 0;
        for (Gonderi gonderi : gonderiler) {
            if (gonderi instanceof EkspresGonderi) {
                EkspresGonderi ekspres = (EkspresGonderi) gonderi;
                if (ekspres.isAyniGun()) ayniGunSayisi++;
            }
        }
        System.out.println("Aynı gün ekspres: " + ayniGunSayisi);
        System.out.printf("İlk gönderinin %%15 indirimli ücreti: %.2f TL%n", gonderiler[0].ucretHesapla(15));
        // new Gonderi("KG000001", "Ali Kaya", "Ayşe Demir", 2.0);
    }
}
