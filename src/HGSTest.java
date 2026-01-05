public class HGSTest {
    public static void main(String[] args) {

        try {
            Otomobil oto = new Otomobil("34ABC34", "HGS123", 2.5, true);
            System.out.println("Normal Geçiş Ücreti: " + oto.gecisUcretiHesapla(100));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            Kamyonet kamyonet = new Kamyonet("06XYZ06", null, 3.0, true);
            System.out.println("Etiketsiz Geçiş Ücreti: " + kamyonet.gecisUcretiHesapla(50));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            Otomobil oto2 = new Otomobil("35AAA35", "HGS999", 2.0, false);
            System.out.println(oto2.gecisUcretiHesapla(-10));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Ömer YEREKAPAN 240404029");
    }
}