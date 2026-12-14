package evcilhayvan;
import java.util.ArrayList;

public abstract class Hayvan {
	
	//encapsulation
	private int id;
	private String isim;
	private int yas;
	private double kilo;
	private String cinsiyet;
	
	//Composition ve Collections
	private ArrayList<Asi> asiListesi = new ArrayList<>();
	private ArrayList<Randevu> randevuListesi = new ArrayList<>();
	
	//Constructor
	public Hayvan(int id, String isim, int yas, double kilo, String cinsiyet) {
		this.id = id;
		this.isim = isim;
		this.yas = yas;
		this.kilo = kilo;
		this.cinsiyet = cinsiyet;
	}
	//Getter metotları
	
	public int getId() {
		return id;
	}
	public String getIsim() {
		return isim;
	}
	public int getYas() {
		return yas;
	}
	public double getKilo() {
		return kilo;
	}
	public String getCinsiyet() {
		return cinsiyet;
	}
	//Setter metotları
	
	public void setIsim(String isim) {
		if (isim.isEmpty()) {
			System.out.println("İsim boş bırakılamaz!");
		}else {
			this.isim = isim;
		}
	}
	public void setYas(int yas) {
		if(yas<0) {
			System.out.println("Negatif yaş giremezsiniz!");
		}else {
			this.yas = yas;
		}
	}
	public void setKilo(double kilo) {
		if(kilo<=0) {
			System.out.println("Girdiğiniz kilo uygun değildir!");
		}else {
			this.kilo = kilo;
		}
	}
	public void setCinsiyet(String cinsiyet) {
		this.cinsiyet = cinsiyet;
	}
	//Abstraction
	
	public abstract String getTur();
	
	//Aşı ekleme
	public void asiEkle (String asiAdi, String asiTarihi, String sonrakiAsiTarihi) {
		Asi asi = new Asi (asiAdi, asiTarihi, sonrakiAsiTarihi);
		asiListesi.add(asi);
		System.out.println("Aşı kaydı başarıyla eklendi.");
	}
	
	//Asi listeleme
	public void asilariListele() {
		if (asiListesi.isEmpty()) {
			System.out.println("Henüz aşı kaydı bulunmamaktadır.");
		}else {
			for (Asi asi : asiListesi) {
				System.out.println ("Aşı adı: " + asi.getAsiAdi());
				System.out.println ("Aşı tarihi: " + asi.getAsiTarihi());
				System.out.println ("Sonraki aşı tarihi: " + asi.getSonrakiAsiTarihi());
				System.out.println ("-----------------------------");
			}
		}
	}
	
	//Hayvan bilgilerini gösterme
	public void bilgileriGoster() {
		System.out.println ("ID: " + id);
		System.out.println ("Tür: " + getTur());
		System.out.println ("İsim: " + isim);
		System.out.println ("Yaş: " + yas);
		System.out.println ("Kilo: " + kilo);
		System.out.println ("Cinsiyet: " + cinsiyet);
	}
	//Randevu ekleme
	public void randevuEkle(String veterinerAdi, String randevuTarihi, String randevuSaati, String randevuNedeni) {
		Randevu randevu = new Randevu(veterinerAdi, randevuTarihi, randevuSaati, randevuNedeni);
		
		randevuListesi.add(randevu);
		
		System.out.println("Veteriner randevusu başarıyla eklenmiştir!");
	}
	//Randevuları listeleme
	public void randevulariListele() {
		if (randevuListesi.isEmpty()) {
			System.out.println("Kayıtlı randevu bulunmamaktadır!");
		}else {
			for (Randevu randevu : randevuListesi) {
				System.out.println("Veteriner: " + randevu.getVeterinerAdi());
				System.out.println("Tarih: " + randevu.getRandevuTarihi());
				System.out.println("Saat: " + randevu.getRandevuSaati());
				System.out.println("Nedeni: " + randevu.getRandevuNedeni());
				System.out.println("-----------------------------");
			}
		}
	}

}
