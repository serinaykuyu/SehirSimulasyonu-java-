/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 17.04.2026
* <p>
* Kullanıcının gördüğü arayüzü oluşturur
* </p>
*/

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Menu {
	private Scanner scanner;  //kullanıcıdan input almak için kullanılır

    public Menu() {
    	this.scanner = new Scanner(System.in);
    }
    public int turSayisiniAl() {
        System.out.print("Oyunun çalışacağı tur sayısını giriniz: ");
        int turSayisi = scanner.nextInt();
        scanner.nextLine();   //buffer temizleme
        return turSayisi;
    }
    public String baslangicDegerleriniAl() {
        System.out.println("Şehirlerin başlangıç değerlerini aralarında boşluk bırakarak giriniz: ");
        return scanner.nextLine();
    }
    
    public void durumYazdir(String baslik, List<Sehir> sehirler) {
        System.out.println("~~ " + baslik + " ~~");
        sehirNufuslariniYazdir(sehirler);
    }

    private void sehirNufuslariniYazdir(List<Sehir> sehirler) {
    	for (int i = 0; i < sehirler.size(); i++) {
            System.out.print("[" + sehirler.get(i).getNufus() + "]");
            
            
            if ((i + 1) % 5 != 0 && i != sehirler.size() - 1) {  //satır sonuna gelmediysek ve sırada eleman varsa - koy
                System.out.print("-");
            }
            
            if ((i + 1) % 5 == 0) {   //5. elemanda alt satıra geç
                System.out.println();
            }
        }
        System.out.println("\n");
    }
    
    public void ekraniTemizle() {   //bu kısmı Fatih Adak hocanın videosundan aldım
        try {
        	if(System.getProperty("os.name").contains("Windows"))
        		new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        	else 
        		Runtime.getRuntime().exec("clear");
        }
        catch (IOException | InterruptedException ex) {}
    }
    
    public void sonEkran(List<Sehir> sehirler) {
    	Sehir secilenSehir = null;
    	
    	while(true) {
    		System.out.print("İncelemek istediğiniz şehrin satır indeksini girin (0'dan başlar): ");
            int satir = scanner.nextInt();
            System.out.print("İncelemek istediğiniz şehrin sütun indeksini girin (0'dan başlar): ");
            int sutun = scanner.nextInt();

            int arananIndeks = (satir * 5) + sutun;  //her staırda 5 şehir yazabiliyoruz ve bunu indexe atarken doğru şehri bulabilmek için 5 ile çarpılır

            if (arananIndeks >= 0 && arananIndeks < sehirler.size()) {   //girilen değerin listede var olup olmadığını kontrol eder
                secilenSehir = sehirler.get(arananIndeks);
                break; //şehir bulundu
            } else {
                System.out.println("Girdiğiniz satır veya sütunda bir şehir yok, lütfen tekrar deneyin.\n");  //şehir bulunmadı
            }
        }
    	
    	int sehirToplamMahalle = 0;
        for (Ilce i : secilenSehir.getIlceler()) {
            sehirToplamMahalle += i.getMahalleler().size();
        }
        int ilceSayaci = 0;   //her yazılan ilçeden sonra diğer ilçeden ayırmak için bir satır "-----" ve bir satır boşluk koyabilmek için
        int toplamIlce = secilenSehir.getIlceler().size();
        
        System.out.println("\nŞehir: " + secilenSehir.getAd() + "  Nüfus: " + secilenSehir.getNufus());
        System.out.println("Toplam İlçe: " + toplamIlce + "  Toplam Mahalle: " + sehirToplamMahalle + "\n");
        
        for (Ilce ilce : secilenSehir.getIlceler()) {
        	ilceSayaci++;
            System.out.println("  İlçe: " + ilce.getAd() + "  Nüfus: " + ilce.getNufus());
            
            int mahalleSayaci = 0;    //her yazılan mahalleden sonra diğer mahalleden ayırmak için bir satır "-----" ve bir satır boşluk koyabilmek için
            int toplamMahalle = ilce.getMahalleler().size();
            
            for (Mahalle mahalle : ilce.getMahalleler()) {
            	mahalleSayaci++;
                System.out.println("  Mahalle: " + mahalle.getAd() + "  Nüfus: " + mahalle.getNufus());
                
                List<Kisi> kisiler = mahalle.getKisiler();
                System.out.println("    Kişiler:");

                for (Kisi kisi : kisiler) {
                	System.out.println("      " + kisi.getId() + " - " + kisi.getIsimSoyisim() + " - Yaş: " + kisi.getYas());   
                }
                
                if (mahalleSayaci < toplamMahalle) {    //eğer son printlenecek mahalle değilse bu çalışır
                    System.out.println("    --------------------------------------------------");
                    System.out.println();
                }
            }
            if (ilceSayaci < toplamIlce) {    //eğer son printlenecek ilçe değilse bu çalışır
                System.out.println("  -------------------------------------------------");
                System.out.println();
            }
        }
        
        System.out.println("\nÇıkmak için Enter tuşuna basınız.");
        try{
            System.in.read();
        } catch (Exception e) {}
        System.out.println("Simülasyon kapatılıyor.");
    }
}
