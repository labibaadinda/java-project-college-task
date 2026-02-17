import java.util.*;
public class Main {
    public static void main(String[] args) {
        // Membuat objek TampilanPesanBaru
        TampilanPesanBaru tpesanbaru = new TampilanPesanBaru();

        // Mengklik tombol Bsend
        tpesanbaru.Bsend.setClicked(true);
		tpesanbaru.Bdelete.setClicked(false);

        // Membuat objek PengirimanPesan
		if(tpesanbaru.Bsend.isClicked()){
			PengirimanPesan pengirimanPesan = new PengirimanPesan(tpesanbaru);

			// Mengisi data pesan baru
			pengirimanPesan.namaPengirim = "Jorji";
			pengirimanPesan.namaPenerima = "Faris";
			pengirimanPesan.isiPesan = "faris wibu";

			// Membuat pesan baru
			pengirimanPesan.BuatPesan();

			// Memeriksa apakah pesan terkirim
			Pesan pesan = pengirimanPesan.pesan;
			if (pesan != null) {
				System.out.println("Pengirim : " + pesan.getPengirim());
				System.out.println("Penerima : " + pesan.getPenerima());
				System.out.println("Isi pesan : " + pesan.getIsi());
			}
		}
		else if(tpesanbaru.Bdelete.isClicked()){
			PenghapusanDraft penghapusan = new PenghapusanDraft();
			penghapusan.resetPenerima();
			penghapusan.resetPengirim();
			penghapusan.resetPesan();
		}
    }
}

