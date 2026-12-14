package evcilhayvan;

public class Asi {
	
	//Encapsulation
	private String asiAdi;
	private String asiTarihi;
	private String sonrakiAsiTarihi;
	
	//Constructor
	public Asi (String asiAdi, String asiTarihi, String sonrakiAsiTarihi) {
		this.asiAdi = asiAdi;
		this.asiTarihi = asiTarihi;
		this.sonrakiAsiTarihi = sonrakiAsiTarihi;
	}
	
	//Getter metotları
	public String getAsiAdi() {
		return asiAdi;
	}
	
	public String getAsiTarihi() {
		return asiTarihi;
	}
	
	public String getSonrakiAsiTarihi() {
		return sonrakiAsiTarihi;
	}
	
	//Setter metotları
	public void setAsiAdi (String asiAdi) {
		if (asiAdi.isEmpty()) {
			System.out.println("Aşı adı boş bırakılamaz!");
		}else {
			this.asiAdi = asiAdi;
		}
	}
	
	public void setAsiTarihi (String asiTarihi) {
		this.asiTarihi = asiTarihi;
	}
	
	public void setSonrakiAsiTarihi (String sonrakiAsiTarihi) {
		this.sonrakiAsiTarihi = sonrakiAsiTarihi;
	}
	

}
