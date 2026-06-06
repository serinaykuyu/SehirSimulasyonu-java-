/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 14.04.2026
* <p>
* Programın ilk şehirlerinin üretildiği ve simülasyonun başladığı yer
* </p>
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import com.github.javafaker.Faker;

public class Oyun {
	private Faker faker;
	
	public Oyun() {
		this.faker = new Faker(new Locale("tr"));
	}
	
	public List<Sehir> sehirleriOlustur(String girdiler){
		List<Sehir> sehirler = new ArrayList<>();
		String[] sayilar = girdiler.split(" "); //boşlukları görünce sayıları ayırarak diziye ekleriz

	    for (String sayiStr : sayilar) {
	        int sayi = Integer.parseInt(sayiStr);  //string olarak aldığımız sayıları matematiksel işlem yapabilmek için int yaptık
	        int ilceSayisi = (sayi / 10) % 10;  //onlar basamağı 
	        int mahalleSayisi = sayi % 10;  //birler basamağı
	
	        
            int yeniMahalle = mahalleSayisi;
            if (yeniMahalle == 0) {  //mahalle yoksa 1 tane varmış gibi ata
                yeniMahalle = 1;
            }

            if (ilceSayisi > 0) {
                while (yeniMahalle % ilceSayisi != 0) {
                    yeniMahalle++;  //bölünene kadar birler basamağını arttırma işlemi
                    if (yeniMahalle > 9) {
                        yeniMahalle = 1;  //9'dan sonra 1 ile devam
                    }
                }
            }
            int toplamMahalleSayisi = yeniMahalle;
            int ilceBasinaDusenMahalle;

            if (ilceSayisi == 0) {  //ilçe yoksa 1 tane ilçe varmış gibi davranarak mahalleleri o ilçeye atarız
                ilceBasinaDusenMahalle = toplamMahalleSayisi;
            } else {
                ilceBasinaDusenMahalle = toplamMahalleSayisi / ilceSayisi;
            }

            int yeniNufus = sayi - mahalleSayisi + yeniMahalle;   //mahalle ve ilçe bölümünü yaparken sadece birler basamağı değişecek şekilde bölünecek
            														//hale getirdikten sonra yeni oluşan nüfusun hesaplanması
            
            while (yeniNufus % toplamMahalleSayisi != 0) { //nüfus tam bölünene kadar arttırılır ve burda ilçe/mahalle gibi sadece birler basamağı değil,
            												//direkt arttırılır
                yeniNufus++;
            }
            
            int mahalleNufusu = yeniNufus / toplamMahalleSayisi;
            Sehir sehir = new Sehir(faker.address().cityName(), yeniNufus);
            
            int donguIlceSayisi;
            if (ilceSayisi == 0) {  //ilçe yoksa 1 ilçe atarız
                donguIlceSayisi = 1;
            } else {
                donguIlceSayisi = ilceSayisi;
            }

            for (int i = 0; i < donguIlceSayisi; i++) {
                Ilce ilce = new Ilce(faker.address().cityName() + " İlçesi", ilceBasinaDusenMahalle * mahalleNufusu);
                for (int j = 0; j < ilceBasinaDusenMahalle; j++) {
                    Mahalle mahalle = new Mahalle(faker.address().streetName() + " Mah.", mahalleNufusu);
                    for (int k = 0; k < mahalleNufusu; k++) {
                        int yas = faker.number().numberBetween(0, 51);
                        Kisi kisi = new Kisi(faker.name().fullName(), yas);
                        mahalle.kisiEkle(kisi);
                    }
                    ilce.mahalleEkle(mahalle);
                }
                sehir.ilceEkle(ilce);
            }
            sehirler.add(sehir);
        }
		return sehirler;
	}
}