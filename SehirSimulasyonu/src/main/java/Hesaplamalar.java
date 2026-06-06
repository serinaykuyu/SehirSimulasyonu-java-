/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 17.04.2026
* <p>
* Kişilerin yaşlanması ve şehirlerin bölünmesi işlemlerini gerçekleştirir
* </p>
*/

import com.github.javafaker.Faker;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Hesaplamalar {
	private List<Sehir> sehirler;
    private Faker faker;
    private static final int SEHIR_BOLUNME_SINIRI = 1000;
    
    public Hesaplamalar(List<Sehir> baslangicSehirleri) {
    	this.sehirler = baslangicSehirleri;
    	this.faker = new Faker(new Locale("tr"));
    }
    public List<Sehir> getSehirler(){return sehirler;}
    
    public void turAtla() {
    	List<Sehir> bolunenSehirler = new ArrayList<>();

        //ilk nüfusu arttırırız
        for (Sehir sehir : sehirler) {
            int birler = sehir.getNufus() % 10;
            int onlar = (sehir.getNufus() / 10) % 10;
            int artisOrani = birler + onlar;

            for (Ilce ilce : sehir.getIlceler()) {
                for (Mahalle mahalle : ilce.getMahalleler()) {
                    mahalleTurAtla(mahalle, artisOrani);
                }
            }
            sehir.nufusGuncelle();

            if (sehir.getNufus() >= SEHIR_BOLUNME_SINIRI) {   //sadece 4 ve üstü basamaklıysa bölünme işlemi yapılır
                bolunenSehirler.add(sehir);
            }
        } 

        //sonra şehri böleriz
        for (Sehir eskiSehir : bolunenSehirler) {
            sehriBol(eskiSehir);
        }
    }
    private void mahalleTurAtla(Mahalle mahalle, int artisOrani) {
        int mevcutNufus = mahalle.getKisiler().size();
        int eklenecekKisi;

        if (artisOrani == 0) {
            eklenecekKisi = 1;
        } else {
            eklenecekKisi = (mevcutNufus * artisOrani) - mevcutNufus;  //dosyada istenen formül
        }

        for (int e = 0; e < eklenecekKisi; e++) {
            int rastgeleYas = faker.number().numberBetween(0, 51); 
            Kisi yeniKisi = new Kisi(faker.name().fullName(), rastgeleYas);
            mahalle.kisiEkle(yeniKisi);
        }
        
        for (Kisi k : mahalle.getKisiler()) {  //tur sonu herkesin yaşı artar
            k.yaslandir();
        }
        mahalle.nufusGuncelle();
    }
    private void sehriBol(Sehir eskiSehir) {
        Sehir yeniSehir = new Sehir(faker.address().cityName(), 0);
        int ilceSayisi = eskiSehir.getIlceler().size();

        if (ilceSayisi > 1) {
            int tasinacakIlceSayisi = ilceSayisi / 2;
            for (int i = 0; i < tasinacakIlceSayisi; i++) {  //eğer 2'ye tam bölünmüyorsa java'da küçük olan sayıya yuvarlanır yani bu işlemle 
            													//az olan sayı yeni şehre ve çok olan sayı eski şehirde kalır
                yeniSehir.ilceEkle(eskiSehir.sonIlceyiSil());
            }
        } else if (ilceSayisi == 1) {      //ilçe sayısı 1'se yeni şehirde 1 ilçe olacak şekilde ayırırız
            Ilce eskiIlce = eskiSehir.getIlceler().get(0);
            Ilce yeniIlce = new Ilce(faker.address().cityName() + " İlçesi", 0);
            yeniSehir.ilceEkle(yeniIlce);

            int mahalleSayisi = eskiIlce.getMahalleler().size();

            if (mahalleSayisi > 1) {
                int tasinacakMahalleSayisi = mahalleSayisi / 2;
                for (int i = 0; i < tasinacakMahalleSayisi; i++) {   //2'ye bölünmüyorsa yine az olan sayı yeni şehre gider
                    yeniIlce.mahalleEkle(eskiIlce.sonMahalleyiSil());
                }
            } else if (mahalleSayisi == 1) {    //mahalle sayısı 1 olursa yeni şehirde de 1 mahalle olur ve nüfus yarıya bölünerek dağıtma işlemi devam eder
                Mahalle eskiMahalle = eskiIlce.getMahalleler().get(0);
                Mahalle yeniMahalle = new Mahalle(faker.address().streetName() + " Mah.", 0);
                yeniIlce.mahalleEkle(yeniMahalle);

                int kisiSayisi = eskiMahalle.getKisiler().size();
                int tasinacakKisiSayisi = kisiSayisi / 2; 

                for (int i = 0; i < tasinacakKisiSayisi; i++) {
                    yeniMahalle.kisiEkle(eskiMahalle.sonKisiyiSil());
                }
            }  
        }
        eskiSehir.nufusGuncelle();
        yeniSehir.nufusGuncelle();
        sehirler.add(yeniSehir);
    }
}

