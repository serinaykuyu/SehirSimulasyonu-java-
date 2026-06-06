/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 14.04.2026
* <p>
* İlçe nesnelerinin tutulduğu domain sınıfı
* </p>
*/

import java.util.ArrayList;
import java.util.List;

public class Ilce {
	private String ad;
	private int nufus;
	private List<Mahalle> mahalleler;

	public Ilce(String ad, int nufus) {
	    this.ad = ad;
	    this.nufus = nufus;
	    this.mahalleler = new ArrayList<>();
	}

	public String getAd() {return ad;}
	public int getNufus() {return nufus;}
	public void setNufus(int nufus) {this.nufus = nufus;}
	public List<Mahalle> getMahalleler() {return mahalleler;}

	public void mahalleEkle(Mahalle mahalle) {
	        this.mahalleler.add(mahalle);
	}
	
	public void nufusGuncelle() {
	    int toplamNufus = 0;
	    for (Mahalle m : this.mahalleler) {
	        m.nufusGuncelle(); //mahallenin güncel olup olmadığını kontrol ediyoruz ilk
	        toplamNufus += m.getNufus();
	    }
	    this.nufus = toplamNufus;
	}
	public Mahalle sonMahalleyiSil() {
        if (!this.mahalleler.isEmpty()) {
            return this.mahalleler.remove(this.mahalleler.size() - 1);
        }
        return null;
    }
}
