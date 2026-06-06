import java.util.ArrayList;
import java.util.List;
/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 14.04.2026
* <p>
* Şehir nesnelerini tutan domain sınıfı
* </p>
*/

public class Sehir {
	private String ad;
    private int nufus;
    private List<Ilce> ilceler;

    public Sehir(String ad, int nufus) {
        this.ad = ad;
        this.nufus = nufus;
        this.ilceler = new ArrayList<>();
    }

    public String getAd() {return ad;}
    public int getNufus() {return nufus;}
    public void setNufus(int nufus) {this.nufus = nufus;}
    public List<Ilce> getIlceler() {return ilceler;}

    public void ilceEkle(Ilce ilce) {
        this.ilceler.add(ilce);
    }
    
    public void nufusGuncelle() {
        int toplamNufus = 0;
        for (Ilce ilce : this.ilceler) {
            ilce.nufusGuncelle(); //ilçe güncel mi diye kontrol
            toplamNufus += ilce.getNufus();
        }
        this.nufus = toplamNufus;
    }
    public Ilce sonIlceyiSil() {
        if (!this.ilceler.isEmpty()) {
            return this.ilceler.remove(this.ilceler.size() - 1);
        }
        return null;
    }
}
