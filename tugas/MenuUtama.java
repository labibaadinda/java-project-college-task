package implementasi_pbo;
import implementasi_pbo.Button;
import java.util.*;


public class MenuUtama {

    private Button Bnew;

    public MenuUtama() {
		Bnew = new Button();
    }
	
    public boolean isBnewclicked() {
		return Bnew.isClicked();
    }
}