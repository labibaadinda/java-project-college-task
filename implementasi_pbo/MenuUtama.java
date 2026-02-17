
import java.util.*;


public class MenuUtama {

    public Button Bnew;

    public MenuUtama() {
		Bnew = new Button();
    }
	
    public boolean isBnewclicked() {
		return Bnew.isClicked();
    }
}