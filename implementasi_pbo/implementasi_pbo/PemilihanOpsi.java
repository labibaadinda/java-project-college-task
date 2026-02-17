
import java.util.*;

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