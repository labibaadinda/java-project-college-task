package implementasi_pbo;
import java.util.*;
import implementasi_pbo.MenuUtama;
import implementasi_pbo.PemilihanOpsi;
import implementasi_pbo.PenghapusanDraft;
import implementasi_pbo.TampilanPesanBaru;
import implementasi_pbo.PengirimanPesan;
import implementasi_pbo.Pesan;

public class Main {
    public static void main(String[] args) {
        // Membuat objek MenuUtama
        MenuUtama menuUtama = new MenuUtama();

        // Mengklik tombol Bnew
        menuUtama.Bnew.setClicked(true);

        // Membuat objek PemilihanOpsi
        PemilihanOpsi pemilihanOpsi = new PemilihanOpsi();

        // Membuat pesan baru
        TampilanPesanBaru tpesanbaru = pemilihanOpsi.tpesanbaru;
        tpesanbaru.labelTo.setText("faris");
        tpesanbaru.labelFrom.setText("jorji");
        tpesanbaru.labelKetik.setText("faris wibu");

        // Mengklik tombol Bsend
        tpesanbaru.Bsend.setClicked(true);

        // Mengirim pesan
        PengirimanPesan pengirimanPesan = new PengirimanPesan(tpesanbaru);
        pengirimanPesan.BuatPesan();

        // Memeriksa apakah pesan terkirim
        Pesan pesan = pengirimanPesan.pesan;
        if (pesan != null) {
            System.out.println("Pesan terkirim dari " + pesan.getPengirim() + " ke " + pesan.getPenerima());
            System.out.println("Isi pesan: " + pesan.getIsi());
        }

        // Mengklik tombol Bdelete
        tpesanbaru.Bdelete.setClicked(true);

        // Melakukan penghapusan draft
        PenghapusanDraft penghapusanDraft = new PenghapusanDraft();


        // Memeriksa apakah draft terhapus
        if (tpesanbaru.labelTo == null && tpesanbaru.labelFrom == null && tpesanbaru.labelKetik == null) {
            System.out.println("Draft pesan berhasil dihapus");
        }
    }
}
