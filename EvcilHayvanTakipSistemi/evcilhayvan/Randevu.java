package evcilhayvan;

public class Randevu {
	
	//Encapsulation
	private String veterinerAdi;
	private String randevuTarihi;
	private String randevuSaati;
	private String randevuNedeni;
	
	//Constructor
	public Randevu (String veterinerAdi, String randevuTarihi, String randevuSaati, String randevuNedeni) {
		this.veterinerAdi = veterinerAdi;
		this.randevuTarihi = randevuTarihi;
		this.randevuSaati = randevuSaati;
		this.randevuNedeni = randevuNedeni;
	}
	//Getter metotları
	public String getVeterinerAdi() {
		return veterinerAdi;
	}
	public String getRandevuTarihi() {
		return randevuTarihi;
	}
	public String getRandevuSaati() {
		return randevuSaati;
	}
	public String getRandevuNedeni() {
		return randevuNedeni;
	}
	//Setter metotları
	public void setVeterinerAdi(String veterinerAdi) {
		if(veterinerAdi.isEmpty()) {
			System.out.println("Veteriner adını boş bırakmayınız!");
		}else {
			this.veterinerAdi = veterinerAdi;
		}
	}
	public void setRandevuTarihi(String randevuTarihi) {
		this.randevuTarihi = randevuTarihi;
	}
	public void setRandevuSaati(String randevuSaati) {
		this.randevuSaati = randevuSaati;
	}
	public void setRandevuNedeni(String randevuNedeni) {
		this.randevuNedeni = randevuNedeni;
	}

}
