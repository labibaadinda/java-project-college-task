package implementasi_pbo;
import java.util.*;
import implementasi_pbo.TampilanPesanBaru;
/**
 * 
 */
public class PemilihanOpsi extends MenuUtama{

    public TampilanPesanBaru tpesanbaru;
	
    public PemilihanOpsi() {
		if(isBnewclicked()){
			tpesanbaru = new TampilanPesanBaru();
		}
    }
}