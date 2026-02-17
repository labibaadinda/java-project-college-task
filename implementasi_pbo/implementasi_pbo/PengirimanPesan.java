
import java.util.*;

/**
 * 
 */
 
public class PengirimanPesan {

    public TampilanPesanBaru tpesanbaru;
    public Pesan pesan;
	public String namaPengirim;
	public String namaPenerima;
	public String isiPesan;
	
    public PengirimanPesan(TampilanPesanBaru tpesanbaru) { 
		this.tpesanbaru = tpesanbaru;
    }
	public void BuatPesan(){
		if (tpesanbaru.isBsendclicked()){
            pesan = new Pesan();
            pesan.setPengirim(namaPengirim);
            pesan.setPenerima(namaPenerima);
            pesan.setIsi(isiPesan);
		}
	}
}