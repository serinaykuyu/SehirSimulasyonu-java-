/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 14.04.2026
* <p>
* Mahalle nesnelerinin tutulduğu domain sınıfı
* </p>
*/

import java.util.ArrayList;
import java.util.List;

public class Mahalle {
	private String ad;
    private int nufus;
    private List<Kisi> kisiler;

    public Mahalle(String ad, int nufus) {
        this.ad = ad;
        this.nufus = nufus;
        this.kisiler = new ArrayList<>(); 
    }

    public String getAd() {return ad;}
    public int getNufus() {return nufus;}
    public void setNufus(int nufus) {this.nufus = nufus;}
    public List<Kisi> getKisiler() {return kisiler;}

    public void kisiEkle(Kisi kisi) {this.kisiler.add(kisi);	}
    
    public void nufusGuncelle() {
        //mahallenin nüfusu direkt olarak kişi listesinin boyutu
        this.nufus = this.kisiler.size();
    }
    public Kisi sonKisiyiSil() {
        if (!this.kisiler.isEmpty()) {
            return this.kisiler.remove(this.kisiler.size() - 1);
        }
        return null;
    }
}
