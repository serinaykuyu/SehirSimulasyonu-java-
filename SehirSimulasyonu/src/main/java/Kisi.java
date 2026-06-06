/**
*
* @author Serinay Kuyu serinay.kuyu@ogr.sakarya.edu.tr
* @since 14.04.2026
* <p>
* Kişi nesnelerinin bilgisini tutan domain sınıfı
* </p>
*/

public class Kisi {
	
	private static int idSayaci = 1; //her eklenen kisiye id gelir yeni kişilerle +1 olur
    private int id;
    private String isimSoyisim;
    private int yas;
 
    public Kisi(String isimSoyisim, int yas) {
        this.id = idSayaci++; 
        this.isimSoyisim = isimSoyisim;
        this.yas = yas;
    }

    // get ve set bilgilere dışarıdan erişmek için
    public int getId() {return id;}
    public String getIsimSoyisim() {return isimSoyisim;}
    public int getYas() {return yas;}
    
    public void setYas(int yas) {this.yas = yas;}
    public void yaslandir() {this.yas++;}
}
