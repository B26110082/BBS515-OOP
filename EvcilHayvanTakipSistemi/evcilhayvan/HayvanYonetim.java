package evcilhayvan;
import java.util.ArrayList;

public class HayvanYonetim {
	
	//Collections ve Encapsulation
	private ArrayList<Hayvan> hayvanListesi = new ArrayList<>();
	
	//Hayvan ekleme
	public void hayvanEkle(Hayvan hayvan) {
		hayvanListesi.add(hayvan);
		System.out.println ("Hayvan başarıyla eklendi!");
	}
	
	//Hayvanları listeleme
	public void hayvanlariListele() {
		if (hayvanListesi.isEmpty()) {
			System.out.println ("Kayıtlı hayvan bulunmamaktadır!");
		}else {
			for(Hayvan hayvan : hayvanListesi) {
				System.out.println ("ID: " + hayvan.getId());
				System.out.println ("İsim: " + hayvan.getIsim());
				System.out.println ("Tür: " + hayvan.getTur());
				System.out.println ("Yaş: " + hayvan.getYas());
				System.out.println ("Kilo: " + hayvan.getKilo());
				System.out.println ("Cinsiyet: " + hayvan.getCinsiyet());
				System.out.println ("------------------------");
			}
		}
	}
	//Hayvan arama
	public Hayvan hayvanAra(int id) {
		for (Hayvan hayvan : hayvanListesi) {
			if(hayvan.getId() == id) {
				return hayvan;
			}
		}
		return null;
	}
	//Hayvan silme
	public void hayvanSil(int id) {
		Hayvan hayvan = hayvanAra(id);
		
		if(hayvan != null) {
			hayvanListesi.remove(hayvan);
			System.out.println("Hayvan başarıyla silindi!");
		}else {
			System.out.println("Silinecek hayvan bulunamadı!");
		}
	}
	//Hayvan bilgilerini güncelleme
	public void hayvanGuncelleme(int id, String isim, int yas, double kilo,String cinsiyet) {
		Hayvan hayvan = hayvanAra (id);
		
		if(hayvan != null) {
			hayvan.setIsim(isim);
			hayvan.setYas(yas);
			hayvan.setKilo(kilo);
			hayvan.setCinsiyet(cinsiyet);
			
			System.out.println("Güncelleme işlemi tamamlandı.");
		}else {
			System.out.println("Güncellenecek hayvan bulunamadı!");
		}
	}
	//Aşı kaydı ekleme
	public void asiKaydiEkle(int id, String asiAdi, String asiTarihi, String sonrakiAsiTarihi) {
		Hayvan hayvan = hayvanAra(id);
		
		if(hayvan != null) {
			hayvan.asiEkle(asiAdi, asiTarihi, sonrakiAsiTarihi);
		}else {
			System.out.println("Hayvan bulunamadı! Aşı kaydı eklenemedi.");
		}
	}
	//Hayvana ait aşı kayıtlarını listeleme
	public void asiKayitlariniListele(int id) {
		Hayvan hayvan = hayvanAra(id);
		
		if(hayvan != null) {
			System.out.println(hayvan.getIsim() + " isimli hayvanın aşı kayıtları:");
			hayvan.asilariListele();
		}else {
			System.out.println("Hayvan bulunamadı! Aşı kayıtları listelenemedi!");
		}
	}
	//Hayvana randevu ekleme
	public void hayvanaRandevuEkle(int id, String veterinerAdi, String randevuTarihi, String randevuSaati, String randevuNedeni) {
		Hayvan hayvan = hayvanAra(id);
		
		if(hayvan != null) {
			hayvan.randevuEkle(veterinerAdi, randevuTarihi, randevuSaati, randevuNedeni);
		}else {
			System.out.println("Hayvan bulunamadı! Randevu eklenemedi.");
		}

}
	//Hayvana ait randevuları listeleme
	public void randevuKayitlariniListele(int id) {
		Hayvan hayvan = hayvanAra(id);
		
		if(hayvan != null) {
			System.out.println(hayvan.getIsim() + " isimlihayvanın randevuları:");
			hayvan.randevulariListele();
		}else {
			System.out.println("Hayvan bulunamadı! Randevular listelenemedi.");
		}
	}
}
