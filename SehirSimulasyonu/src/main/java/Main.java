/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 14.04.2026
* <p>
* Oyun Hesaplama ve Menu sınıflarını birleştirerek bütünleştirip programı çalıştırır
* </p>
*/

import java.util.List;

public class Main {
	public static void main(String[] args) {
		Menu menu = new Menu();
		int turSayisi = menu.turSayisiniAl();
		String girdiler = menu.baslangicDegerleriniAl();
		
		Oyun oyun = new Oyun();
		List<Sehir> baslangicSehirleri = oyun.sehirleriOlustur(girdiler);
		
		Hesaplamalar hesapla = new Hesaplamalar(baslangicSehirleri);
		
		menu.durumYazdir("BAŞLANGIÇ DURUMU", hesapla.getSehirler());   //durumları yazmayı genel bir fonksiyon yaptığım için başlığı burada belirliyorum 
																	 //(fonksiyonda başlık değişken)
        menu.ekraniTemizle();
        for (int i = 0; i < turSayisi; i++) {
            hesapla.turAtla();
            menu.durumYazdir("TUR " + (i + 1), hesapla.getSehirler());
            menu.ekraniTemizle();
        }
        
        menu.durumYazdir("SON DURUM", hesapla.getSehirler());
        menu.sonEkran(hesapla.getSehirler());
        
    }
} 
