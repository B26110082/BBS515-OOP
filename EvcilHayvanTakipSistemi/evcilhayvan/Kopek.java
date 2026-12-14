package evcilhayvan;

//Inheritance
public class Kopek extends Hayvan {

	public Kopek(int id, String isim, int yas, double kilo, String cinsiyet) {
		super(id, isim, yas, kilo, cinsiyet);
		
	}

	@Override
	public String getTur() {
		return "Köpek";
	}

}
