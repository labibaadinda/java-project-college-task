package implementasi_pbo;
import java.util.*;

/**
 * 
 */
public class PenghapusanDraft extends TampilanPesanBaru{
	public PenghapusanDraft(){
		if(isBdeleteclicked()){
			resetPenerima();
			resetPengirim();
			resetPesan();
		}
	}
}