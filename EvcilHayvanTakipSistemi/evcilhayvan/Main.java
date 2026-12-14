package evcilhayvan;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner (System.in);
		
		HayvanYonetim yonetim = new HayvanYonetim();
		
		int secim = -1;
		do {
			try {
			System.out.println("\n--- EVCİL HAYVAN TAKİP SİSTEMİ ---");
			System.out.println("1. Hayvan ekle");
			System.out.println("2. Hayvanları listele");
			System.out.println("3. Hayvan ara");
			System.out.println("4. Hayvan sil");
			System.out.println("5. Aşı kaydı ekle");
			System.out.println("6. Aşı kayıtlarını listele");
			System.out.println("7. Veteriner randevusu ekle");
			System.out.println("8. Randevuları listele");
			System.out.println("9. Hayvan bilgilerini güncelle");
			System.out.println("0. Çıkış");
			System.out.println("Seçiminizi giriniz: ");
			
			secim = scanner.nextInt();
			scanner.nextLine();
			
			switch (secim) {
			
			case 1:
				System.out.print("Hayvan ID: ");
				int id = scanner.nextInt();
				scanner.nextLine();
				
				if (yonetim.hayvanAra(id) != null) {
					System.out.println("Bu ID numarası zaten kayıtlıdır!");
					break;
				}
				
				System.out.print("Hayvanın ismi: ");
				String isim = scanner.nextLine();
				
				if (isim.matches(".*[0-9].*")) {
					System.out.println("Hayvan ismi rakam olmamalıdır!");
					break;
				}
				
				System.out.print("Hayvanın yaşı: ");
				int yas = scanner.nextInt();
				
				System.out.print("Hayvanın kilosu: ");
				double kilo = scanner.nextDouble();
				scanner.nextLine();
				
				System.out.print("Hayvanın cinsiyeti: ");
				String cinsiyet = scanner.nextLine();
				
				if(!cinsiyet.equalsIgnoreCase("Dişi") && !cinsiyet.equalsIgnoreCase("Erkek")) {
					System.out.println("Cinsiyet Dişi veya Erkek olmalıdır!");
					break;
				}
				
				System.out.println("1. Kedi");
				System.out.println("2. Köpek");
				System.out.println("Hayvanın türünü seçiniz: ");
				int tur = scanner.nextInt();
				scanner.nextLine();
				
				if(id <= 0) {
					System.out.println("ID pozitif olmalıdır!");
					break;
				}
				
				if(isim.trim().isEmpty()) {
					System.out.println("Hayvan ismi boş olamaz!");
					break;
				}
				
				if(yas < 0) {
					System.out.println("Yaş negatif olamaz!");
					break;
				}
				
				if(kilo <= 0) {
					System.out.println("Kilo pozitif olmalıdır!");
					break;
				}
				
				if(yonetim.hayvanAra(id) != null) {
					System.out.println("Bu ID zaten kullanılmaktadır!");
					break;
				}
				//Polymorphism
				Hayvan hayvan;
				
				if (tur == 1) {
					hayvan = new Kedi(id, isim, yas, kilo, cinsiyet);
					yonetim.hayvanEkle(hayvan);
				}else if(tur == 2) {
					hayvan = new Kopek(id, isim, yas, kilo, cinsiyet);
					yonetim.hayvanEkle(hayvan);
				}else {
					System.out.println("Geçersiz hayvan türü seçtiniz!");
				}
				break;
				
			case 2:
				yonetim.hayvanlariListele();
				break;
				
			case 3:
				System.out.print("Aramak istediğiniz hayvanın ID numarası: ");
				int arananId = scanner.nextInt();
				scanner.nextLine();
				
				Hayvan arananHayvan = yonetim.hayvanAra(arananId);
				
				if (arananHayvan != null) {
					arananHayvan.bilgileriGoster();
				}else {
					System.out.println("Aradığınız hayvan bulunamadı!");
				}
				break;
				
			case 4:
				System.out.print("Silmek istediğiniz hayvanın ID numarası: ");
				int silinecekId = scanner.nextInt();
				scanner.nextLine();
				
				yonetim.hayvanSil(silinecekId);
				break;
				
			case 5:
				System.out.print("Hayvan ID: ");
				int asiId = scanner.nextInt();
				scanner.nextLine();
				
				if (yonetim.hayvanAra(asiId) == null) {
					System.out.println("Hayvan bulunamadı! Aşı kaydı eklenemedi.");
					break;
				}
				
				System.out.print("Aşı adı: ");
				String asiAdi = scanner.nextLine();
				
				System.out.print("Aşı tarihi: ");
				String asiTarihi = scanner.nextLine();
				
				System.out.print("Sonraki aşı tarihi: ");
				String sonrakiAsiTarihi = scanner.nextLine();
				
				yonetim.asiKaydiEkle(asiId, asiAdi, asiTarihi, sonrakiAsiTarihi);
				break;
				
			case 6:
				System.out.print("Hayvan ID: ");
				int asiListeId = scanner.nextInt();
				scanner.nextLine();
				
				yonetim.asiKayitlariniListele(asiListeId);
				break;
				
			case 7:
				System.out.print("Hayvan ID: ");
				int randevuId = scanner.nextInt();
				scanner.nextLine();
				
				if (yonetim.hayvanAra(randevuId) == null) {
					System.out.println("Hayvan bulunamadı! Randevu eklenemedi.");
					break;
				}
				
				System.out.print("Veteriner adı: ");
				String veterinerAdi = scanner.nextLine();
				
				System.out.print("Randevu tarihi: ");
				String randevuTarihi = scanner.nextLine();
				
				System.out.print("Randevu saati: ");
				String randevuSaati = scanner.nextLine();
				
				System.out.print("Randevu nedeni: ");
				String randevuNedeni = scanner.nextLine();
				
				yonetim.hayvanaRandevuEkle(randevuId, veterinerAdi, randevuTarihi, randevuSaati, randevuNedeni);
				break;
				
			case 8:
				System.out.print("Hayvan ID: ");
				int randevuListeId = scanner.nextInt();
				scanner.nextLine();
				
				yonetim.randevuKayitlariniListele(randevuListeId);
				break;
				
			case 9:
				System.out.print("Güncellenecek hayvanın ID numarası: ");
				int guncelId = scanner.nextInt();
				scanner.nextLine();
				
				if (yonetim.hayvanAra(guncelId) == null) {
					System.out.println("Güncellenecek hayvan bulunamadı!");
					break;
				}
				
				System.out.print("Yeni isim: ");
				String yeniIsim = scanner.nextLine();
				
				System.out.print("Yeni yaş: ");
				int yeniYas = scanner.nextInt();
				
				System.out.print("Yeni kilo: ");
				double yeniKilo = scanner.nextDouble();
				scanner.nextLine();
				
				System.out.print("Yeni cinsiyet: ");
				String yeniCinsiyet = scanner.nextLine();
				
				if(yeniIsim.trim().isEmpty()) {
					System.out.println("Hayvan ismi boş olamaz!");
					break;
				}
				
				if(yeniYas < 0) {
					System.out.println("Yaş negatif olamaz!");
					break;
				}
				
				if(yeniKilo <= 0) {
					System.out.println("Kilo pozitif olmalıdır!");
					break;
				}
				
				yonetim.hayvanGuncelleme(guncelId, yeniIsim, yeniYas, yeniKilo, yeniCinsiyet);
				break;
				
			case 0:
				System.out.println("Programdan çıkılıyor...");
				break;
				
			default:
				System.out.println("Geçersiz seçim yaptınız!");
			
			}
			}catch(InputMismatchException e) {
				System.out.println("Hatalı giriş! Lütfen sayı giriniz.");
				scanner.nextLine();
				secim = -1;
			}
			
		}while(secim != 0);
		
		scanner.close();
		
	}

}
