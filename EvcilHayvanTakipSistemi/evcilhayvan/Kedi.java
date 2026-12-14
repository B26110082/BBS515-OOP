package evcilhayvan;

//Inheritance
public class Kedi extends Hayvan {

	public Kedi(int id, String isim, int yas, double kilo, String cinsiyet) {
		super(id, isim, yas, kilo, cinsiyet);
		
	}

	@Override
	public String getTur() {
		return "Kedi";
	}

}
