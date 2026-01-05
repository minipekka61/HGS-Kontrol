public class Arac {
    protected String plaka;
    protected String hgsEtiketNo;
    protected double kmBasiUcret;

    public Arac(String plaka, String hgsEtiketNo, double kmBasiUcret) {
        this.plaka = plaka;
        this.hgsEtiketNo = hgsEtiketNo;
        this.kmBasiUcret = kmBasiUcret;
    }

    public void etiketKontrolEt() throws HgsEtiketException {
        if (hgsEtiketNo == null || hgsEtiketNo.isEmpty()) {
            throw new HgsEtiketException("HGS etiketi okunamadı!");
        }
    }

    public double gecisUcretiHesapla(double km)
            throws KmBilgisiException, HgsEtiketException {

        if (km <= 0) {
            throw new KmBilgisiException("Geçersiz km bilgisi!");
        }

        double toplamUcret = km * kmBasiUcret;

        try {
            etiketKontrolEt();
        } catch (HgsEtiketException e) {
            return toplamUcret * 3;
        }

        return toplamUcret;
    }
}